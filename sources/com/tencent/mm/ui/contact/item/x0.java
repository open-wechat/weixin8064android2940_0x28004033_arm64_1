package com.tencent.mm.ui.contact.item;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class x0 extends a {
    public CharSequence B;
    public final w0 C;
    public final b D;

    public x0(int i16) {
        super(6, i16);
        this.C = new w0(this);
        this.D = new v0(this);
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public void a(Context context, b bVar) {
        String string = context.getString(R.string.icq);
        String string2 = context.getString(R.string.icp);
        String str = this.f193925p;
        this.B = es2.q.e(string, string2, fs2.i.e(str, str, false, false)).f233078a;
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public c b() {
        return this.C;
    }
}
