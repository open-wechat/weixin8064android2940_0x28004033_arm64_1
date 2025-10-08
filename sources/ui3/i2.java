package ui3;

import android.content.res.Resources;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tencent.mm.plugin.recordvideo.plugin.parent.VendorEffectSettingView;

/* loaded from: classes3.dex */
public final class i2 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f373129d;

    /* renamed from: e */
    public final /* synthetic */ VendorEffectSettingView f373130e;

    /* renamed from: f */
    public final /* synthetic */ int f373131f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f373132g;

    public i2(TextView textView, VendorEffectSettingView vendorEffectSettingView, int i16, di5.l lVar) {
        this.f373129d = textView;
        this.f373130e = vendorEffectSettingView;
        this.f373131f = i16;
        this.f373132g = lVar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
        this.f373129d.setText(this.f373130e.getResources().getString(this.f373131f, Integer.valueOf(i16)));
        this.f373132g.invoke(Integer.valueOf(i16));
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
