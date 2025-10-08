package nt2;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.gallery.picker.tab.MediaTabFragment;
import com.tencent.mm.plugin.gallery.ui.MediaTabAlbumUI;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.CustomViewPager;
import com.tencent.mm.ui.gallery.BaseMediaTabActivity;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import j45.o0;
import java.util.ArrayList;
import java.util.Iterator;
import ph5.d0;

/* loaded from: classes9.dex */
public final class o extends i implements ViewPager.OnPageChangeListener {

    /* renamed from: f */
    public final ArrayList f314632f;

    /* renamed from: g */
    public VASCommonFragment f314633g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f314632f = new ArrayList();
    }

    public final void K3(int i16, di5.l callback) {
        Object next;
        kotlin.jvm.internal.o.g(callback, "callback");
        Iterator it = this.f314632f.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (i16 == ((Number) ((oh5.l) next).f319907d).intValue()) {
                    break;
                }
            }
        }
        oh5.l lVar = (oh5.l) next;
        VASCommonFragment vASCommonFragment = lVar != null ? (VASCommonFragment) lVar.f319908e : null;
        if (vASCommonFragment == null) {
            callback.invoke(null);
            return;
        }
        VASActivity vASActivity = vASCommonFragment.f197740p;
        if (vASActivity == null) {
            vASCommonFragment.V(new j(callback, vASCommonFragment));
        } else {
            kotlin.jvm.internal.o.e(vASActivity, "null cannot be cast to non-null type com.tencent.mm.ui.gallery.BaseMediaTabActivity");
            callback.invoke((BaseMediaTabActivity) vASActivity);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        VASActivity vASActivity;
        VASCommonFragment vASCommonFragment = this.f314633g;
        boolean z16 = false;
        if (vASCommonFragment != null && (vASActivity = vASCommonFragment.f197740p) != null) {
            vASActivity.onBackPressed();
            z16 = true;
        }
        m2.j("MicroMsg.MediaPickerUIC", "onBackPressed, consume result=" + z16, null);
        return z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v18, types: [com.tencent.mm.ui.vas.VASCommonFragment] */
    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        ArrayList arrayList;
        MediaTabFragment mediaTabFragment;
        MediaTabFragment vASCommonFragment;
        m2.j("MicroMsg.MediaPickerUIC", "onCreate", null);
        Intent intent = getActivity().getIntent();
        int[] intArrayExtra = intent.getIntArrayExtra("MediaTabTypeList");
        kotlin.jvm.internal.o.e(intArrayExtra, "null cannot be cast to non-null type kotlin.IntArray");
        int length = intArrayExtra.length;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            arrayList = this.f314632f;
            if (i16 >= length) {
                break;
            }
            int i18 = intArrayExtra[i16];
            int i19 = i17 + 1;
            Intent intent2 = new Intent();
            Bundle bundleExtra = intent.getBundleExtra("MediaTabTypeList" + i18);
            if (bundleExtra == null) {
                bundleExtra = new Bundle();
            }
            intent2.putExtras(bundleExtra);
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            if (i18 != 1) {
                if (i18 == 2) {
                    int i26 = MMRecordUI.f146413s;
                    MediaTabFragment mediaTabFragment2 = (MediaTabFragment) o0.a(MMRecordUI.class, intent2, false, false, false, MediaTabFragment.class, 28, null);
                    mediaTabFragment2.S = true;
                    vASCommonFragment = mediaTabFragment2;
                } else if (i18 != 3) {
                    vASCommonFragment = new VASCommonFragment();
                } else {
                    int i27 = SnsAlbumPickerUI.I;
                    intent2.setClass(context, SnsAlbumPickerUI.class);
                    intent2.putExtra("album_show_footerbar", false);
                    intent2.putExtra("album_select_only", true);
                    intent2.putExtra("album_show_source_type", 11);
                    MediaTabFragment mediaTabFragment3 = (MediaTabFragment) o0.a(SnsAlbumPickerUI.class, intent2, false, false, false, MediaTabFragment.class, 28, null);
                    mediaTabFragment3.R = true;
                    mediaTabFragment3.S = true;
                    vASCommonFragment = mediaTabFragment3;
                }
                mediaTabFragment = vASCommonFragment;
            } else {
                intent2.putExtra("is_multi_tab_with_record", true);
                intent2.putExtra("key_check_permission_on_create", false);
                int i28 = MediaTabAlbumUI.f130209f2;
                MediaTabFragment mediaTabFragment4 = (MediaTabFragment) o0.a(MediaTabAlbumUI.class, intent2, false, false, false, MediaTabFragment.class, 28, null);
                mediaTabFragment4.R = false;
                mediaTabFragment = mediaTabFragment4;
            }
            m2.j("MicroMsg.MediaPickerUIC", "index:" + i17 + " type:" + i18 + " fragment:" + mediaTabFragment, null);
            arrayList.add(new oh5.l(Integer.valueOf(i18), mediaTabFragment));
            if (i17 == I3()) {
                this.f314633g = mediaTabFragment;
            }
            K3(i18, new k(getIntent().getIntExtra("MediaOptScene", -1), i18 != 1 ? i18 != 2 ? i18 != 3 ? qq1.c.MainUI : qq1.c.MediaTabSnsAlbumUI : qq1.c.MediaTabCaptureUI : qq1.c.MediaTabAlbumUI));
            i16++;
            i17 = i19;
        }
        CustomViewPager customViewPagerJ3 = J3();
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        kotlin.jvm.internal.o.f(supportFragmentManager, "getSupportFragmentManager(...)");
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((VASCommonFragment) ((oh5.l) it.next()).f319908e);
        }
        customViewPagerJ3.setAdapter(new q(supportFragmentManager, arrayList2));
        J3().setOffscreenPageLimit(intArrayExtra.length - 1);
        J3().addOnPageChangeListener(this);
        K3(intArrayExtra[I3()], new n(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m2.j("MicroMsg.MediaPickerUIC", "onDestroy", null);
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
        ArrayList arrayList = this.f314632f;
        oh5.l lVar = (oh5.l) arrayList.get(i16);
        if (lVar == null) {
            return;
        }
        VASCommonFragment vASCommonFragment = this.f314633g;
        VASCommonFragment vASCommonFragment2 = (VASCommonFragment) lVar.f319908e;
        this.f314633g = vASCommonFragment2;
        boolean zB = kotlin.jvm.internal.o.b(vASCommonFragment2, vASCommonFragment);
        Object obj = lVar.f319907d;
        if (!zB) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((oh5.l) next).f319908e, vASCommonFragment)) {
                        break;
                    }
                }
            }
            oh5.l lVar2 = (oh5.l) next;
            m2.j("MicroMsg.MediaPickerUIC", "onPageSelected:" + ((Number) obj).intValue() + " unselected:" + lVar2, null);
            K3(lVar2 != null ? ((Number) lVar2.f319907d).intValue() : -1, new l(this));
        }
        K3(((Number) obj).intValue(), new m(this));
    }
}
