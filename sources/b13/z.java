package b13;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import nt0.x1;

/* loaded from: classes13.dex */
public class z extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f11082a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, Looper looper) {
        super(looper);
        this.f11082a = a0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        a0 a0Var = this.f11082a;
        switch (i16) {
            case 1:
                a0Var.f10944a.setText(a0Var.f10954k);
                break;
            case 2:
                boolean z16 = a0Var.f10952i;
                boolean z17 = a0Var.f10953j;
                if (!z16 && !z17) {
                    int i17 = a0Var.f10949f;
                    TextView textView = a0Var.f10944a;
                    textView.setTextColor(i17);
                    textView.invalidate();
                    int iIntValue = ((Integer) message.obj).intValue();
                    Context context = a0Var.f10945b;
                    if (iIntValue != 0) {
                        textView.setText(context.getResources().getQuantityString(R.plurals.f45669a7, iIntValue, Integer.valueOf(iIntValue)));
                        break;
                    } else {
                        textView.setText(context.getString(R.string.k1k));
                        break;
                    }
                }
                break;
            case 3:
                if (!a0Var.f10953j && !a0Var.f10952i) {
                    TextView textView2 = a0Var.f10944a;
                    a0Var.f10954k = textView2.getText().toString();
                    textView2.setTextColor(a0Var.f10948e);
                    textView2.invalidate();
                    p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                    String str = (String) message.obj;
                    ((o53.a) u0Var).getClass();
                    textView2.setText(a0Var.f10945b.getString(R.string.k1q, x1.c(str)));
                    if (a0Var.f10952i || a0Var.f10953j) {
                        a0.a(a0Var, true);
                        break;
                    }
                } else {
                    removeMessages(3);
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 3;
                    messageObtain.obj = message.obj;
                    sendMessage(messageObtain);
                    break;
                }
                break;
            case 4:
                if (!a0Var.f10953j && !a0Var.f10952i) {
                    TextView textView3 = a0Var.f10944a;
                    a0Var.f10954k = textView3.getText().toString();
                    textView3.setTextColor(a0Var.f10948e);
                    textView3.invalidate();
                    p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
                    String str2 = (String) message.obj;
                    ((o53.a) u0Var2).getClass();
                    textView3.setText(a0Var.f10945b.getString(R.string.k1r, x1.c(str2)));
                    if (a0Var.f10952i || a0Var.f10953j) {
                        a0.a(a0Var, true);
                        break;
                    }
                } else {
                    removeMessages(4);
                    Message messageObtain2 = Message.obtain();
                    messageObtain2.what = 4;
                    messageObtain2.obj = message.obj;
                    sendMessage(messageObtain2);
                    break;
                }
                break;
            case 5:
                a0Var.f10953j = true;
                a0Var.f10952i = false;
                int i18 = a0Var.f10948e;
                TextView textView4 = a0Var.f10944a;
                textView4.setTextColor(i18);
                textView4.invalidate();
                p53.u0 u0Var3 = (p53.u0) bv4.n0.c(p53.u0.class);
                String str3 = (String) message.obj;
                ((o53.a) u0Var3).getClass();
                textView4.setText(a0Var.f10945b.getString(R.string.k1s, x1.c(str3)));
                break;
            case 6:
                a0Var.f10952i = true;
                a0Var.f10953j = false;
                int i19 = a0Var.f10948e;
                TextView textView5 = a0Var.f10944a;
                textView5.setTextColor(i19);
                textView5.invalidate();
                textView5.setText(a0Var.f10945b.getString(R.string.k1p));
                break;
            case 7:
                a0Var.f10953j = true;
                int i26 = a0Var.f10950g;
                TextView textView6 = a0Var.f10944a;
                textView6.setTextColor(i26);
                textView6.invalidate();
                textView6.setText(a0Var.f10945b.getString(R.string.k1u));
                a0Var.f10954k = textView6.getText().toString();
                a0.a(a0Var, true);
                break;
            case 8:
                int i27 = a0Var.f10951h;
                TextView textView7 = a0Var.f10944a;
                textView7.setTextColor(i27);
                textView7.invalidate();
                textView7.setText(a0Var.f10945b.getString(R.string.k1v));
                break;
            case 9:
                a0Var.f10952i = false;
                if (!a0Var.f10953j) {
                    a0Var.b(true);
                    break;
                }
                break;
            case 10:
                a0Var.f10953j = false;
                a0Var.b(false);
                break;
        }
    }
}
