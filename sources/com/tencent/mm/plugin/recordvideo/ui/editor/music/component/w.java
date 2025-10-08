package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class w implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public final /* synthetic */ x f146998d;

    /* renamed from: e */
    public final /* synthetic */ z f146999e;

    public w(x xVar, z zVar) {
        this.f146998d = xVar;
        this.f146999e = zVar;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        Object next;
        x xVar = this.f146998d;
        oh5.l lVar = (oh5.l) xVar.f147005o.get(i16);
        if (lVar == null) {
            return;
        }
        String str = xVar.f147004n;
        MusicPickerDataFragment musicPickerDataFragment = xVar.f147006p;
        xVar.f147006p = (MusicPickerDataFragment) lVar.f319908e;
        if (musicPickerDataFragment != null) {
            musicPickerDataFragment.V();
        }
        Bundle bundle = new Bundle();
        if (kotlin.jvm.internal.o.b(xVar.f147006p, musicPickerDataFragment)) {
            return;
        }
        Iterator it = xVar.f147005o.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((oh5.l) next).f319908e, musicPickerDataFragment)) {
                    break;
                }
            }
        }
        oh5.l lVar2 = (oh5.l) next;
        Integer num = lVar2 != null ? (Integer) lVar2.f319907d : null;
        m2.j(xVar.f147004n, "onPageSelected:" + ((Number) lVar.f319907d).intValue() + " unselected:" + num, null);
        MusicPickerDataFragment musicPickerDataFragment2 = xVar.f147006p;
        if (musicPickerDataFragment2 != null) {
            musicPickerDataFragment2.W();
        }
        bundle.putInt("key_page_to_select", i16);
        this.f146999e.f(y.f147010d, bundle);
    }
}
