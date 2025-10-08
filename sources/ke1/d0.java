package ke1;

import android.os.Message;
import com.tencent.mm.plugin.appbrand.widget.picker.YANumberPicker;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes12.dex */
public class d0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ YANumberPicker f288793a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(YANumberPicker yANumberPicker, String str) {
        super(str);
        this.f288793a = yANumberPicker;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int iJ;
        int i16 = message.what;
        YANumberPicker yANumberPicker = this.f288793a;
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            YANumberPicker.a(yANumberPicker, message.arg1, message.arg2, message.obj);
            return;
        }
        int i17 = 0;
        if (!yANumberPicker.f86593y0.c()) {
            if (yANumberPicker.f86594y1 == 0) {
                yANumberPicker.n(1);
            }
            yANumberPicker.f86586v1.sendMessageDelayed(yANumberPicker.g(1, 0, 0, message.obj), 32L);
            return;
        }
        if (yANumberPicker.M1 != 0) {
            if (yANumberPicker.f86594y1 == 0) {
                yANumberPicker.n(1);
            }
            int i18 = yANumberPicker.M1;
            int i19 = yANumberPicker.H1;
            if (i18 < (-i19) / 2) {
                int i26 = (int) (((i19 + i18) * 300.0f) / i19);
                yANumberPicker.f86593y0.d(0, yANumberPicker.N1, 0, i19 + i18, i26 * 3);
                iJ = yANumberPicker.j(yANumberPicker.N1 + yANumberPicker.H1 + yANumberPicker.M1);
                i17 = i26;
            } else {
                int i27 = (int) (((-i18) * 300.0f) / i19);
                yANumberPicker.f86593y0.d(0, yANumberPicker.N1, 0, i18, i27 * 3);
                i17 = i27;
                iJ = yANumberPicker.j(yANumberPicker.N1 + yANumberPicker.M1);
            }
            yANumberPicker.postInvalidate();
        } else {
            yANumberPicker.n(0);
            iJ = yANumberPicker.j(yANumberPicker.N1);
        }
        Message messageG = yANumberPicker.g(2, yANumberPicker.F, iJ, message.obj);
        if (yANumberPicker.f86590x0) {
            yANumberPicker.f86588w1.sendMessageDelayed(messageG, i17 * 2);
        } else {
            yANumberPicker.f86586v1.sendMessageDelayed(messageG, i17 * 2);
        }
    }
}
