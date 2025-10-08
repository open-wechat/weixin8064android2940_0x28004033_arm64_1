package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class x extends b {

    /* renamed from: h, reason: collision with root package name */
    public final int[] f147001h;

    /* renamed from: i, reason: collision with root package name */
    public final int f147002i;

    /* renamed from: m, reason: collision with root package name */
    public final di5.l f147003m;

    /* renamed from: n, reason: collision with root package name */
    public final String f147004n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f147005o;

    /* renamed from: p, reason: collision with root package name */
    public MusicPickerDataFragment f147006p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f147007q;

    /* renamed from: r, reason: collision with root package name */
    public final ViewPager.OnPageChangeListener f147008r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(ViewGroup parent, z status, int[] tabTypeArray, int i16, di5.l fragmentCreator) {
        super(parent, status);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(tabTypeArray, "tabTypeArray");
        kotlin.jvm.internal.o.g(fragmentCreator, "fragmentCreator");
        this.f147001h = tabTypeArray;
        this.f147002i = i16;
        this.f147003m = fragmentCreator;
        this.f147004n = "MicroMsg.MusicPagerComponent[" + hashCode() + ']';
        this.f147005o = new ArrayList();
        this.f147007q = oh5.h.a(new v(this, parent));
        this.f147008r = new w(this, status);
    }

    @Override // qj3.b
    public void b() throws Resources.NotFoundException {
        ArrayList arrayList;
        int[] tabTypeArray = this.f147001h;
        kotlin.jvm.internal.o.g(tabTypeArray, "tabTypeArray");
        int length = tabTypeArray.length;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            arrayList = this.f147005o;
            if (i16 >= length) {
                break;
            }
            int i19 = tabTypeArray[i16];
            int i26 = i17 + 1;
            MusicPickerDataFragment musicPickerDataFragment = (MusicPickerDataFragment) this.f147003m.invoke(Integer.valueOf(i19));
            m2.j(this.f147004n, "initViewPager index:" + i17 + " type:" + i19 + " fragment:" + musicPickerDataFragment, null);
            arrayList.add(new oh5.l(Integer.valueOf(i19), musicPickerDataFragment));
            if (i19 == this.f147002i) {
                this.f147006p = musicPickerDataFragment;
                i18 = i17;
            }
            i16++;
            i17 = i26;
        }
        ViewPager viewPagerD = d();
        if (viewPagerD != null) {
            Context context = this.f146916g;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
            kotlin.jvm.internal.o.f(supportFragmentManager, "getSupportFragmentManager(...)");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((MusicPickerDataFragment) ((oh5.l) it.next()).f319908e);
            }
            viewPagerD.setAdapter(new b0(supportFragmentManager, arrayList2));
        }
        ViewPager viewPagerD2 = d();
        if (viewPagerD2 != null) {
            viewPagerD2.setOffscreenPageLimit(tabTypeArray.length - 1);
        }
        ViewPager viewPagerD3 = d();
        if (viewPagerD3 != null) {
            viewPagerD3.addOnPageChangeListener(this.f147008r);
        }
        if (i18 >= 0) {
            d().setCurrentItem(i18);
        }
    }

    public final Fragment c(int i16) {
        Object next;
        Iterator it = this.f147005o.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Number) ((oh5.l) next).f319907d).intValue() == i16) {
                break;
            }
        }
        oh5.l lVar = (oh5.l) next;
        if (lVar != null) {
            return (MusicPickerDataFragment) lVar.f319908e;
        }
        return null;
    }

    public final ViewPager d() {
        return (ViewPager) ((oh5.n) this.f147007q).getValue();
    }
}
