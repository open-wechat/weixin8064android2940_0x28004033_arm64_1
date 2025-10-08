package ch;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes11.dex */
public class r extends s {

    /* renamed from: f, reason: collision with root package name */
    public final TextView f23757f;

    public r(View view) {
        super(view);
        this.f23757f = (TextView) view.findViewById(R.id.oqh);
    }

    @Override // ch.s
    public void h(h hVar) {
        g gVar = (g) hVar;
        this.f23759d = gVar;
        if (TextUtils.isEmpty(gVar.f23728d)) {
            return;
        }
        this.f23757f.setText(gVar.f23728d);
    }
}
