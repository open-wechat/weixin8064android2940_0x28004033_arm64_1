package com.tencent.mm.plugin.finder.live.multistream.panel.preview;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ui.TXCloudVideoView;
import fj0.d;
import h62.z;
import hc2.a;
import java.util.LinkedList;
import jc2.k;
import jc2.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ld2.g2;
import oe2.n0;
import oe2.o1;
import oe2.p1;
import oh5.g;
import oh5.h;
import qb2.nc;
import wq4.rz3;
import wq4.xz3;
import xh0.t;
import xh0.u;
import xh0.w;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000fB\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eR!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/multistream/panel/preview/MultiStreamPreviewView;", "Landroid/widget/FrameLayout;", "Ljava/util/LinkedList;", "Lwq4/xz3;", "h", "Loh5/g;", "getEnterLiveStep", "()Ljava/util/LinkedList;", "enterLiveStep", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "jc2/k", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MultiStreamPreviewView extends FrameLayout {

    /* renamed from: d */
    public w f105878d;

    /* renamed from: e */
    public TXCloudVideoView f105879e;

    /* renamed from: f */
    public ImageView f105880f;

    /* renamed from: g */
    public a f105881g;

    /* renamed from: h, reason: from kotlin metadata */
    public final g enterLiveStep;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiStreamPreviewView(Context context) {
        super(context.getApplicationContext());
        o.g(context, "context");
        this.enterLiveStep = h.a(l.f279117d);
        b(context);
    }

    public final LinkedList<xz3> getEnterLiveStep() {
        return (LinkedList) this.enterLiveStep.getValue();
    }

    public final void b(Context context) {
        o.g(context, "context");
        this.f105879e = new TXCloudVideoView(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setVisibility(8);
        this.f105880f = imageView;
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        View view = this.f105880f;
        if (view == null) {
            o.o("bgView");
            throw null;
        }
        addView(view, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        View view2 = this.f105879e;
        if (view2 == null) {
            o.o("videoView");
            throw null;
        }
        addView(view2, layoutParams2);
        u uVar = new u(context);
        this.f105878d = uVar;
        uVar.d(true);
        w wVar = this.f105878d;
        if (wVar != null) {
            ((t) wVar).E(new k(this));
        }
        w wVar2 = this.f105878d;
        if (wVar2 != null) {
            ((t) wVar2).D(true);
        }
    }

    public final void c(a data) {
        o.g(data, "data");
        getEnterLiveStep().clear();
        LinkedList<xz3> enterLiveStep = getEnterLiveStep();
        xz3 xz3Var = new xz3();
        xz3Var.set(0, "startPlay");
        xz3Var.set(1, Long.valueOf(SystemClock.elapsedRealtime()));
        enterLiveStep.add(xz3Var);
        this.f105881g = data;
        StringBuilder sb6 = new StringBuilder("startPlay: ");
        sb6.append(this.f105878d);
        sb6.append(" hashCode: ");
        w wVar = this.f105878d;
        sb6.append(wVar != null ? wVar.hashCode() : 0);
        m2.j("MultiStreamPreviewView", sb6.toString(), null);
        ImageView imageView = this.f105880f;
        if (imageView == null) {
            o.o("bgView");
            throw null;
        }
        imageView.setVisibility(8);
        TXCloudVideoView tXCloudVideoView = this.f105879e;
        if (tXCloudVideoView == null) {
            o.o("videoView");
            throw null;
        }
        tXCloudVideoView.removeVideoView();
        TXCloudVideoView tXCloudVideoView2 = this.f105879e;
        if (tXCloudVideoView2 == null) {
            o.o("videoView");
            throw null;
        }
        tXCloudVideoView2.addVideoView(new TextureView(getContext()));
        w wVar2 = this.f105878d;
        if (wVar2 != null) {
            ((t) wVar2).C(g2.c(g2.f297647a, "MultiStreamPreviewView", true, null, data.f260517f, 0, 0, 52, null));
        }
        StringBuilder sb7 = new StringBuilder("start player: ");
        sb7.append(this.f105878d);
        sb7.append(" hashCode: ");
        w wVar3 = this.f105878d;
        sb7.append(wVar3 != null ? wVar3.hashCode() : 0);
        m2.j("MultiStreamPreviewView", sb7.toString(), null);
        rz3 rz3Var = data.f260517f;
        if (rz3Var != null && rz3Var.V >= rz3Var.W) {
            w wVar4 = this.f105878d;
            if (wVar4 != null) {
                ((t) wVar4).K(1);
            }
        } else {
            w wVar5 = this.f105878d;
            if (wVar5 != null) {
                ((t) wVar5).K(0);
            }
        }
        w wVar6 = this.f105878d;
        if (wVar6 != null) {
            TXCloudVideoView tXCloudVideoView3 = this.f105879e;
            if (tXCloudVideoView3 == null) {
                o.o("videoView");
                throw null;
            }
            w.L(wVar6, tXCloudVideoView3, null, 2, null);
        }
        w wVar7 = this.f105878d;
        if (wVar7 != null) {
            ((t) wVar7).E(new k(this));
        }
        w wVar8 = this.f105878d;
        if (wVar8 != null) {
            String str = data.f260516e;
            rz3 rz3Var2 = data.f260517f;
            z zVar = (z) nc.f334681a.i(z.class);
            w.A(wVar8, str, 1, rz3Var2, zVar != null ? zVar.C3() : null, false, 16, null);
        }
        p1 p1Var = p1.f319052a;
        d dVarC = p1Var.c();
        n0 n0Var = new n0(data.f260515d, f40.f119622f);
        ImageView imageView2 = this.f105880f;
        if (imageView2 != null) {
            dVarC.c(n0Var, imageView2, p1Var.h(o1.f319029h));
        } else {
            o.o("bgView");
            throw null;
        }
    }

    public final void d() {
        StringBuilder sb6 = new StringBuilder("stopPlay: ");
        sb6.append(this.f105878d);
        sb6.append(" hashCode: ");
        w wVar = this.f105878d;
        sb6.append(wVar != null ? wVar.hashCode() : 0);
        m2.j("MultiStreamPreviewView", sb6.toString(), null);
        w wVar2 = this.f105878d;
        if (wVar2 != null) {
            w.s(wVar2, true, false, false, 6, null);
        }
        ImageView imageView = this.f105880f;
        if (imageView != null) {
            imageView.setVisibility(8);
        } else {
            o.o("bgView");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiStreamPreviewView(Context context, AttributeSet attributeSet) {
        super(context.getApplicationContext(), attributeSet);
        o.g(context, "context");
        this.enterLiveStep = h.a(l.f279117d);
        b(context);
    }
}
