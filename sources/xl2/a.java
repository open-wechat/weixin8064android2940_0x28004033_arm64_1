package xl2;

import androidx.activity.ComponentActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import lq1.v;
import oh5.l;
import ph5.b1;

/* loaded from: classes2.dex */
public final class a implements d {

    /* renamed from: a */
    public float f424680a;

    /* renamed from: b */
    public boolean f424681b;

    /* renamed from: c */
    public boolean f424682c;

    /* renamed from: d */
    public final /* synthetic */ FinderHomeSlideProfileUI f424683d;

    public a(FinderHomeSlideProfileUI finderHomeSlideProfileUI) {
        this.f424683d = finderHomeSlideProfileUI;
    }

    public void a(float f16, int i16, boolean z16) {
        FinderHomeSlideProfileUI finderHomeSlideProfileUI = this.f424683d;
        VASCommonFragment vASCommonFragment = finderHomeSlideProfileUI.f122083t;
        if (((vASCommonFragment != null ? vASCommonFragment.f197740p : null) instanceof FinderProfileUI) && !this.f424681b && !this.f424682c && !z16) {
            if (f16 > this.f424680a && i16 == 1) {
                ((kq1.a) ((v) n0.c(v.class))).Qb("left_slide_enter_profile_page", null, b1.d(new l("comment_scene", Integer.valueOf(finderHomeSlideProfileUI.getA()))), 1, false);
                this.f424681b = true;
            }
            float f17 = this.f424680a;
            if (!(f17 == 0.0f) && f17 > f16 && i16 == 1) {
                v vVar = (v) n0.c(v.class);
                VASCommonFragment vASCommonFragment2 = finderHomeSlideProfileUI.f122083t;
                VASActivity vASActivity = vASCommonFragment2 != null ? vASCommonFragment2.f197740p : null;
                FinderProfileUI finderProfileUI = vASActivity instanceof FinderProfileUI ? (FinderProfileUI) vASActivity : null;
                ((kq1.a) vVar).Qb("right_slide_exit_profile_page", null, b1.d(new l("comment_scene", finderProfileUI != null ? Integer.valueOf(finderProfileUI.getA()) : null)), 1, false);
                this.f424682c = true;
            }
        }
        this.f424680a = f16;
        FinderHomeSlideProfileUI.T6(finderHomeSlideProfileUI, i16);
    }

    public void b(int i16) {
        FinderProfileUI finderProfileUI;
        FinderHomeSlideProfileUI finderHomeSlideProfileUI = this.f424683d;
        if (i16 == 0) {
            if (this.f424682c) {
                VASCommonFragment vASCommonFragment = finderHomeSlideProfileUI.f122083t;
                ComponentActivity componentActivity = vASCommonFragment != null ? vASCommonFragment.f197740p : null;
                finderProfileUI = componentActivity instanceof FinderProfileUI ? (FinderProfileUI) componentActivity : null;
                if (finderProfileUI != null) {
                    finderProfileUI.V6(true);
                }
                this.f424682c = false;
            }
            this.f424681b = false;
        } else if (i16 == 1) {
            if (this.f424681b) {
                VASCommonFragment vASCommonFragment2 = finderHomeSlideProfileUI.f122083t;
                ComponentActivity componentActivity2 = vASCommonFragment2 != null ? vASCommonFragment2.f197740p : null;
                finderProfileUI = componentActivity2 instanceof FinderProfileUI ? (FinderProfileUI) componentActivity2 : null;
                if (finderProfileUI != null) {
                    finderProfileUI.V6(false);
                }
                this.f424681b = false;
            }
            this.f424682c = false;
        }
        FinderHomeSlideProfileUI.T6(finderHomeSlideProfileUI, i16);
    }
}
