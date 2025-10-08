package ba5;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes2.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f13955d;

    public b(TextView textView) {
        this.f13955d = textView;
    }

    @Override // java.lang.Runnable
    public void run() {
        float fJ = is4.a.j(a3.f181960a);
        TextView textView = this.f13955d;
        textView.setTextSize(0, textView.getTextSize() / fJ);
    }
}
