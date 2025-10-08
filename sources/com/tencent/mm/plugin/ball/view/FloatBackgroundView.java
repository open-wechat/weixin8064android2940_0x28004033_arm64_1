package com.tencent.mm.plugin.ball.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.ui.l;
import com.tencent.mm.plugin.ball.ui.n;
import com.tencent.mm.sdk.platformtools.m2;
import fi1.a;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import ki1.b0;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/ball/view/FloatBackgroundView;", "Landroid/widget/RelativeLayout;", "", "disable", "Loh5/f0;", "setDisableAlphaUpdate", "getDisableAlphaUpdate", "getAnimatingHide", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FloatBackgroundView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Set f88022d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f88023e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f88024f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    public final void a(boolean z16) {
        m2.j("MicroMsg.FloatBackgroundView", "showBackgroundView show: " + z16, null);
        if (z16) {
            if (getVisibility() == 0) {
                m2.j("MicroMsg.FloatBackgroundView", "float background already show", null);
                return;
            } else {
                setVisibility(0);
                return;
            }
        }
        if (getVisibility() == 8) {
            m2.j("MicroMsg.FloatBackgroundView", "float background already hide", null);
        } else {
            setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        o.g(event, "event");
        if ((event.getKeyCode() != 4 && event.getKeyCode() != 3 && event.getKeyCode() != 82) || event.getAction() != 0) {
            return super.dispatchKeyEvent(event);
        }
        Iterator it = ((CopyOnWriteArraySet) this.f88022d).iterator();
        while (it.hasNext()) {
            n nVar = ((l) ((a) it.next())).f87891a;
            ContentFloatBallView contentFloatBallView = nVar.f87903e;
            if (contentFloatBallView != null) {
                contentFloatBallView.h();
            }
            nVar.n();
        }
        return true;
    }

    /* renamed from: getAnimatingHide, reason: from getter */
    public final boolean getF88024f() {
        return this.f88024f;
    }

    /* renamed from: getDisableAlphaUpdate, reason: from getter */
    public final boolean getF88023e() {
        return this.f88023e;
    }

    public final void setDisableAlphaUpdate(boolean z16) {
        m2.j("MicroMsg.FloatBackgroundView", "setDisableAlphaUpdate disable: " + z16, null);
        this.f88023e = z16;
    }

    public /* synthetic */ FloatBackgroundView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBackgroundView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f88022d = new CopyOnWriteArraySet();
        View.inflate(context, R.layout.f45248e94, this);
        setBackgroundColor(context.getResources().getColor(R.color.UN_BW_0_Alpha_0_2));
        setOnClickListener(new b0(this));
    }
}
