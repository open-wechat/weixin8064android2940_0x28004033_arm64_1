package wm4;

import android.content.res.Resources;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tencent.mm.plugin.xlabeffect.XLabEffectSettingView;

/* loaded from: classes3.dex */
public final class a5 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f393696d;

    /* renamed from: e */
    public final /* synthetic */ XLabEffectSettingView f393697e;

    /* renamed from: f */
    public final /* synthetic */ int f393698f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f393699g;

    public a5(TextView textView, XLabEffectSettingView xLabEffectSettingView, int i16, di5.l lVar) {
        this.f393696d = textView;
        this.f393697e = xLabEffectSettingView;
        this.f393698f = i16;
        this.f393699g = lVar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
        this.f393696d.setText(this.f393697e.getResources().getString(this.f393698f, Integer.valueOf(i16)));
        this.f393699g.invoke(Integer.valueOf(i16));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
    }
}
