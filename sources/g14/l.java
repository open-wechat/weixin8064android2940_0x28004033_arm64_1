package g14;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f235124d;

    public l(m mVar) {
        this.f235124d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f235124d;
        TextView textView = mVar.f235129n;
        textView.setTextColor(textView.getResources().getColor(R.color.f36060ti));
        TextView textView2 = mVar.f235129n;
        textView2.setText(textView2.getResources().getString(R.string.jit));
        mVar.f235128m.setImageResource(R.drawable.c5o);
    }
}
