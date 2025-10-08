package k51;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f286309d;

    public b(Context context) {
        this.f286309d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f286309d;
        Toast toastMakeText = co.a.makeText(context, "", 3000);
        View viewInflate = View.inflate(context, R.layout.f44481rq, null);
        ((WeImageView) viewInflate.findViewById(R.id.f43532oe2)).setImageResource(R.raw.icons_outlined_colorful_handoff_success);
        TextView textView = (TextView) viewInflate.findViewById(R.id.f43533oe3);
        textView.setText(context.getString(R.string.a2c));
        textView.getViewTreeObserver().addOnGlobalLayoutListener(new a(this, textView));
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.setView(viewInflate);
        toastMakeText.show();
    }
}
