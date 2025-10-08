package com.tencent.mm.plugin.ball.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010&\u001a\u00020\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u00a2\u0006\u0004\b)\u0010*B#\b\u0016\u0012\u0006\u0010&\u001a\u00020\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\u0006\u0010,\u001a\u00020+\u00a2\u0006\u0004\b)\u0010-R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$\u00a8\u0006."}, d2 = {"Lcom/tencent/mm/plugin/ball/view/FloatBallAudioWaveRootView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "e", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mContext", "Landroid/view/View;", "f", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "setRoot", "(Landroid/view/View;)V", "root", "Lcom/tencent/mm/plugin/ball/view/FloatBallAudioWaveView;", "g", "Lcom/tencent/mm/plugin/ball/view/FloatBallAudioWaveView;", "getLeftWave", "()Lcom/tencent/mm/plugin/ball/view/FloatBallAudioWaveView;", "setLeftWave", "(Lcom/tencent/mm/plugin/ball/view/FloatBallAudioWaveView;)V", "leftWave", "h", "getRightWave", "setRightWave", "rightWave", "Landroid/widget/TextView;", "i", "Landroid/widget/TextView;", "getTitleTxt", "()Landroid/widget/TextView;", "setTitleTxt", "(Landroid/widget/TextView;)V", "titleTxt", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FloatBallAudioWaveRootView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f88025d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public Context mContext;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public View root;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public FloatBallAudioWaveView leftWave;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public FloatBallAudioWaveView rightWave;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public TextView titleTxt;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatBallAudioWaveRootView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final FloatBallAudioWaveView getLeftWave() {
        return this.leftWave;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final FloatBallAudioWaveView getRightWave() {
        return this.rightWave;
    }

    public final View getRoot() {
        return this.root;
    }

    public final TextView getTitleTxt() {
        return this.titleTxt;
    }

    public final void setLeftWave(FloatBallAudioWaveView floatBallAudioWaveView) {
        o.g(floatBallAudioWaveView, "<set-?>");
        this.leftWave = floatBallAudioWaveView;
    }

    public final void setMContext(Context context) {
        o.g(context, "<set-?>");
        this.mContext = context;
    }

    public final void setRightWave(FloatBallAudioWaveView floatBallAudioWaveView) {
        o.g(floatBallAudioWaveView, "<set-?>");
        this.rightWave = floatBallAudioWaveView;
    }

    public final void setRoot(View view) {
        o.g(view, "<set-?>");
        this.root = view;
    }

    public final void setTitleTxt(TextView textView) {
        o.g(textView, "<set-?>");
        this.titleTxt = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallAudioWaveRootView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f88025d = "MicroMsg.FloatBallAudioWaveRootView";
        this.mContext = context;
        View viewInflate = View.inflate(context, R.layout.e7d, this);
        o.f(viewInflate, "inflate(...)");
        this.root = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.f43816pg4);
        o.f(viewFindViewById, "findViewById(...)");
        this.leftWave = (FloatBallAudioWaveView) viewFindViewById;
        View viewFindViewById2 = this.root.findViewById(R.id.f43817pg5);
        o.f(viewFindViewById2, "findViewById(...)");
        this.rightWave = (FloatBallAudioWaveView) viewFindViewById2;
        View viewFindViewById3 = this.root.findViewById(R.id.pg6);
        o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.titleTxt = textView;
        oj.o0(textView.getPaint(), 0.8f);
    }
}
