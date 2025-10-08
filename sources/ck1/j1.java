package ck1;

import android.app.Activity;
import android.content.Intent;
import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.ui.tools.q5;

/* loaded from: classes7.dex */
public class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f24486a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24487b;

    /* renamed from: c, reason: collision with root package name */
    public q5 f24488c;

    public j1(Activity activity, String str) {
        this.f24486a = activity;
        this.f24487b = str;
    }

    public boolean a(int i16, int i17, Intent intent) {
        if (i16 != 1) {
            return false;
        }
        if (i17 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("be_send_card_name");
            String stringExtra2 = intent.getStringExtra("received_card_name");
            boolean booleanExtra = intent.getBooleanExtra("Is_Chatroom", false);
            String stringExtra3 = intent.getStringExtra("custom_send_text");
            ((u5) p53.s1.a()).ga(stringExtra, stringExtra2, booleanExtra, null);
            ((u5) p53.s1.a()).ma(stringExtra3, stringExtra2);
            Activity activity = this.f24486a;
            com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.fw6), null, activity, null, null);
        }
        return true;
    }
}
