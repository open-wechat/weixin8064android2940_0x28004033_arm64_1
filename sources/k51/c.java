package k51;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f286310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f286311e;

    public c(Context context, String str) {
        this.f286310d = context;
        this.f286311e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f286310d;
        Toast toastMakeText = co.a.makeText(context, "", 3000);
        View viewInflate = View.inflate(context, R.layout.d0k, null);
        ((TextView) viewInflate.findViewById(R.id.f43533oe3)).setText(this.f286311e);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.setView(viewInflate);
        toastMakeText.show();
    }
}
