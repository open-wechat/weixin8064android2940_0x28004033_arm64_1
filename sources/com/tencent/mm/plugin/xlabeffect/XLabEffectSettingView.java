package com.tencent.mm.plugin.xlabeffect;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tencent.mm.R;
import di5.l;
import hn0.q;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wm4.a5;
import wm4.p4;
import wm4.r4;
import wm4.t4;
import wm4.v4;
import wm4.x4;
import wm4.z4;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011B\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u0010\u0010\u0012R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/xlabeffect/XLabEffectSettingView;", "Landroid/widget/FrameLayout;", "Lhn0/q;", "d", "Lhn0/q;", "getCameraView", "()Lhn0/q;", "setCameraView", "(Lhn0/q;)V", "cameraView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-xlabeffect_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class XLabEffectSettingView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public q cameraView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XLabEffectSettingView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View.inflate(context, R.layout.a6b, this);
        p4 p4Var = p4.f393894a;
        a(R.id.psn, R.id.pso, R.string.f49435lc4, p4.f393895b, new r4(this));
        a(R.id.psh, R.id.psi, R.string.f49432lc1, p4.f393896c, new t4(this));
        a(R.id.psj, R.id.psk, R.string.f49433lc2, p4.f393897d, new v4(this));
        a(R.id.psl, R.id.psm, R.string.f49434lc3, p4.f393898e, new x4(this));
        a(R.id.psf, R.id.psg, R.string.f49431lc0, p4.f393899f, new z4(this));
        setBackgroundColor(-1);
    }

    public final void a(int i16, int i17, int i18, int i19, l lVar) {
        View viewFindViewById = findViewById(i16);
        o.f(viewFindViewById, "findViewById(...)");
        SeekBar seekBar = (SeekBar) viewFindViewById;
        View viewFindViewById2 = findViewById(i17);
        o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        textView.setText(getResources().getString(i18, Integer.valueOf(i19)));
        seekBar.setProgress(i19);
        seekBar.setOnSeekBarChangeListener(new a5(textView, this, i18, lVar));
    }

    public final q getCameraView() {
        return this.cameraView;
    }

    public final void setCameraView(q qVar) {
        this.cameraView = qVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XLabEffectSettingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XLabEffectSettingView(Context context) {
        this(context, null);
        o.g(context, "context");
    }
}
