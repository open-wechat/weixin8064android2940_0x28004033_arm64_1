package pp3;

import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUplogUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class z implements com.tencent.mm.ui.widget.picker.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f329702a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FixToolsUplogUI f329703b;

    public z(FixToolsUplogUI fixToolsUplogUI, long j16) {
        this.f329703b = fixToolsUplogUI;
        this.f329702a = j16;
    }

    @Override // com.tencent.mm.ui.widget.picker.n
    public void onResult(boolean z16, int i16, int i17, int i18) {
        if (z16) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(String.format("%02d", Integer.valueOf(i16)));
            stringBuffer.append(".");
            stringBuffer.append(String.format("%02d", Integer.valueOf(i17)));
            stringBuffer.append(".");
            stringBuffer.append(String.format("%02d", Integer.valueOf(i18)));
            this.f329703b.f150715m.setText(stringBuffer);
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(String.format("%02d", Integer.valueOf(i16)));
            stringBuffer2.append(String.format("%02d", Integer.valueOf(i17)));
            stringBuffer2.append(String.format("%02d", Integer.valueOf(i18)));
            FixToolsUplogUI.f150708t = stringBuffer2.toString();
            m2.j("MicroMsg.FixToolsUplogUI", "uplog choose time maxTime[%d], date[%s]", Long.valueOf(this.f329702a), FixToolsUplogUI.f150708t);
        }
    }
}
