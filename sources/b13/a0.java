package b13;

import android.content.Context;
import android.graphics.Color;
import android.os.Looper;
import android.os.Message;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class a0 {

    /* renamed from: a */
    public final TextView f10944a;

    /* renamed from: b */
    public final Context f10945b;

    /* renamed from: c */
    public ArrayList f10946c;

    /* renamed from: d */
    public boolean f10947d = true;

    /* renamed from: e */
    public final int f10948e = Color.parseColor("#44FEBB");

    /* renamed from: f */
    public final int f10949f = Color.parseColor("#FFFFFF");

    /* renamed from: g */
    public final int f10950g = Color.parseColor("#E54646");

    /* renamed from: h */
    public final int f10951h = Color.parseColor("#FFC90C");

    /* renamed from: i */
    public boolean f10952i = false;

    /* renamed from: j */
    public boolean f10953j = false;

    /* renamed from: k */
    public String f10954k = "";

    /* renamed from: l */
    public final q3 f10955l = new z(this, Looper.getMainLooper());

    public a0(Context context, ViewGroup viewGroup, String str) {
        this.f10945b = context;
        TextView textView = (TextView) viewGroup.findViewById(R.id.obc);
        this.f10944a = textView;
        textView.invalidate();
        this.f10946c = new ArrayList();
        Iterator it = x03.j0.ya().b(str).iterator();
        while (it.hasNext()) {
            this.f10946c.add((String) it.next());
        }
        b(false);
    }

    public static void a(a0 a0Var, boolean z16) {
        q3 q3Var = a0Var.f10955l;
        q3Var.removeMessages(1);
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        if (z16) {
            q3Var.sendMessageDelayed(messageObtain, 100L);
        } else {
            q3Var.sendMessage(messageObtain);
        }
    }

    public final void b(boolean z16) {
        q3 q3Var = this.f10955l;
        q3Var.removeMessages(2);
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = Integer.valueOf(this.f10946c.size());
        this.f10946c.size();
        if (z16) {
            q3Var.sendMessageDelayed(messageObtain, 100L);
        } else {
            q3Var.sendMessage(messageObtain);
        }
    }
}
