package m44;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.teenmode.ui.TeenModePrivatePwdUI;
import com.tencent.mm.plugin.teenmode.ui.TeenModeVerifyPwdUI;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;
import wq4.rz;

/* loaded from: classes7.dex */
public class d2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r3 f302480a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnDismissListener f302481b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f302482c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f302483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f302484e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f302485f;

    public d2(t1 t1Var, r3 r3Var, DialogInterface.OnDismissListener onDismissListener, Activity activity, int i16, String str, int i17) {
        this.f302480a = r3Var;
        this.f302481b = onDismissListener;
        this.f302482c = activity;
        this.f302483d = i16;
        this.f302484e = str;
        this.f302485f = i17;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f302480a.dismiss();
        DialogInterface.OnDismissListener onDismissListener = this.f302481b;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(null);
        }
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            boolean z16 = ((rz) fVar.f66523d).f409400d;
            int i16 = this.f302485f;
            String str = this.f302484e;
            int i17 = this.f302483d;
            Activity activity = this.f302482c;
            if (z16) {
                Intent intent = new Intent(activity, (Class<?>) TeenModePrivatePwdUI.class);
                intent.putExtra("intent_process", 1);
                intent.putExtra("intent_extra_biz_type", i17);
                intent.putExtra("intent_extra_biz_key", str);
                Activity activity2 = this.f302482c;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.k(activity2, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService$6", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            } else {
                Intent intent2 = new Intent(activity, (Class<?>) TeenModeVerifyPwdUI.class);
                intent2.putExtra("intent_extra_biz_type", i17);
                intent2.putExtra("intent_extra_biz_key", str);
                Activity activity3 = this.f302482c;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(i16));
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.k(activity3, arrayList2.toArray(), "com/tencent/mm/plugin/teenmode/model/TeenModeService$6", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            }
        }
        return null;
    }
}
