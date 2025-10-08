package sp0;

import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.FancyTextSegment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.ReplaceStyleView;
import rq0.k9;
import zo0.i0;

/* loaded from: classes6.dex */
public final class d0 extends i0 implements xp0.h {
    public final oh5.g A;
    public final oh5.g B;
    public MJID C;
    public String D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.A = oh5.h.a(new b0(this));
        this.B = oh5.h.a(new a0(this));
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        return new t(getActivity());
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0045  */
    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void U3(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r11) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sp0.d0.U3(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x010a  */
    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void V3() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sp0.d0.V3():void");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void Y3() {
        kq0.d panelLevel;
        k9 k9VarJ3 = J3();
        t tVar = (t) this.f65158w;
        if (tVar == null || (panelLevel = tVar.getPanelLevel()) == null) {
            panelLevel = kq0.d.f293554f;
        }
        k9.V3(k9VarJ3, panelLevel, null, 2, null);
    }

    @Override // zo0.i0
    public dq0.c f4(zo0.e page) {
        kotlin.jvm.internal.o.g(page, "page");
        int iOrdinal = page.ordinal();
        if (iOrdinal == 0) {
            return new dq0.c(getString(R.string.lkj), zo0.e.f446465e, new gq0.j(getActivity()));
        }
        if (iOrdinal == 1) {
            return new dq0.c(getString(R.string.lkk), zo0.e.f446466f, new ReplaceStyleView(getActivity(), null, 0, 6, null));
        }
        throw new oh5.j();
    }

    @Override // zo0.i0
    public String g4() throws Resources.NotFoundException {
        MJID mjid = this.C;
        pq0.h hVarC4 = mjid == null ? null : L3().c4(mjid);
        if (hVarC4 == null) {
            String string = js4.m.a(getContext()).getString(R.string.ln_);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        FancyTextSegment fancyTextSegment = hVarC4.f329822p;
        fancyTextSegment.getClass();
        Timeline timelineD = fancyTextSegment.D();
        return timelineD != null ? FancyTextSegment.M0(fancyTextSegment, timelineD) : "";
    }

    @Override // zo0.i0
    public void j4(CharSequence charSequence) {
        String string;
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        kotlinx.coroutines.l.d(getMainScope(), null, null, new c0(this, string, null), 3, null);
        if (string.length() == 0) {
            t tVar = (t) this.f65158w;
            if (tVar != null) {
                tVar.J();
                return;
            }
            return;
        }
        t tVar2 = (t) this.f65158w;
        if (tVar2 != null) {
            tVar2.Q();
        }
    }

    @Override // xp0.h
    public void k1(vp0.a stickerData) {
        kotlin.jvm.internal.o.g(stickerData, "stickerData");
        yp0.h hVarM4 = m4();
        hVarM4.getClass();
        kotlinx.coroutines.l.d(hVarM4.f438292b, null, null, new yp0.e(stickerData, hVarM4, vp0.b.f385288e, null), 3, null);
    }

    public final yp0.h m4() {
        return (yp0.h) ((oh5.n) this.B).getValue();
    }

    @Override // zo0.i0
    /* renamed from: n4, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void q4(t panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
        super.q4(panel);
        panel.setSelectedCallback(this);
        View stylePageView = panel.getStylePageView();
        ReplaceStyleView replaceStyleView = stylePageView instanceof ReplaceStyleView ? (ReplaceStyleView) stylePageView : null;
        if (replaceStyleView == null) {
            return;
        }
        replaceStyleView.setGetPanelDiffHeight(new s(panel));
    }

    @Override // d05.o, d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        m4().d();
    }
}
