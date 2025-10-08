package rq0;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.SoundTrackPanel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public final class j6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ po0.l f348056d;

    /* renamed from: e */
    public final /* synthetic */ w6 f348057e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(po0.l lVar, w6 w6Var) {
        super(1);
        this.f348056d = lVar;
        this.f348057e = w6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        Object next;
        float fZ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        po0.l lVar = this.f348056d;
        if (lVar.f329148c && lVar.f329148c) {
            lVar.f329146a.setShow(false);
        }
        w6 w6Var = this.f348057e;
        w6Var.getClass();
        ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        Map mapDa = ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).da();
        mapDa.put("view_id", "mjpublisher_enter_bgm_adjust");
        ((kq1.a) vVar).Qb("mjpublisher_enter_bgm_adjust", null, mapDa, 6, false);
        ViewGroup viewGroup = w6Var.f348453w;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("musicTipContainer");
            throw null;
        }
        ViewParent parent = viewGroup.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            SoundTrackPanel soundTrackPanel = w6Var.D;
            if (soundTrackPanel == null) {
                soundTrackPanel = new SoundTrackPanel(w6Var.getContext(), null, 0, false, 14, null);
                soundTrackPanel.setOnLyricVisibleChangedListener(new s6(w6Var));
                soundTrackPanel.setOnOSTVolumeChangedListener(new t6(w6Var));
                soundTrackPanel.setOnBgmVolumeChangedListener(new u6(w6Var));
                viewGroup2.addView(soundTrackPanel, new ConstraintLayout.LayoutParams(-1, -1));
                w6Var.D = soundTrackPanel;
            }
            pq0.a0 a0Var = w6Var.L3().f348262w;
            if (a0Var == null) {
                fZ = 0.5f;
            } else {
                Iterator it = ((ArrayList) a0Var.f329777g.f329857e).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((pq0.r) next) instanceof pq0.c) {
                        break;
                    }
                }
                pq0.c cVar = next instanceof pq0.c ? (pq0.c) next : null;
                fZ = cVar == null ? 1.0f : cVar.z();
            }
            soundTrackPanel.f(fZ, w6Var.P3(), w6Var.R3(), zBooleanValue);
            ViewGroup viewGroup3 = w6Var.f348453w;
            if (viewGroup3 == null) {
                kotlin.jvm.internal.o.o("musicTipContainer");
                throw null;
            }
            viewGroup3.bringToFront();
        }
        return oh5.f0.f319900a;
    }
}
