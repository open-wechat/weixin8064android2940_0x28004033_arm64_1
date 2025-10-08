package b55;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class a extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f12729d;

    public a(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.f44339ns, this);
        this.f12729d = (TextView) findViewById(R.id.obc);
    }

    public void setTitle(String str) {
        this.f12729d.setText(str);
    }
}
