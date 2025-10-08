package ei2;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import org.json.JSONException;
import s65.n0;
import wq4.al2;

/* loaded from: classes.dex */
public final class n extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f221564a;

    public n(p pVar) {
        this.f221564a = pVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            p pVar = this.f221564a;
            Activity context = pVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
            z3.f97244a.a(String.valueOf(al2VarJ3.getInteger(5)), "", al2VarJ3.getString(1), "chatroom_page_start_live", "");
            p.C3(pVar, 1);
        }
    }
}
