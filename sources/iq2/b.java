package iq2;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.i0;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class b extends i0 {
    public b(Context context) {
        super(context, R.style.f49672fd);
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.aa9);
        getWindow().setLayout(-1, -2);
        getWindow().setGravity(80);
        findViewById(R.id.dnw).setOnClickListener(new a(this));
    }
}
