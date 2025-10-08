package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.text.SpannableString;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.List;
import java.util.regex.Pattern;
import nt0.x1;
import r53.i3;

/* loaded from: classes7.dex */
public class p extends a {
    public static final Pattern G = Pattern.compile(";");
    public fs2.w B;
    public CharSequence C;
    public CharSequence D;
    public final o E;
    public final n F;

    public p(int i16) {
        super(3, i16);
        this.E = new o(this);
        this.F = new n(this);
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public void a(Context context, b bVar) throws Resources.NotFoundException {
        boolean z16;
        boolean z17;
        boolean z18;
        String[] strArrSplit;
        List list;
        boolean z19 = false;
        if (this.B != null) {
            if (this.A == null) {
                rg0.j1.i();
                f(((u1) ((i3) rg0.j1.s(i3.class))).fa().L(this.B.f233145e));
                if (this.A == null) {
                    rg0.j1.i();
                    f(((u1) ((i3) rg0.j1.s(i3.class))).fa().f0(this.B.f233145e));
                }
            }
            z16 = true;
        } else {
            z16 = false;
        }
        d3 d3Var = this.A;
        if (d3Var == null) {
            m2.j("MicroMsg.ChatroomDataItem", "filling dataItem Occur Error Contact is null, position=%d", Integer.valueOf(this.f193911b));
            return;
        }
        this.f193896y = d3Var.h1();
        if (!z16) {
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            d3 d3Var2 = this.A;
            String strH1 = d3Var2.h1();
            ((o53.a) u0Var).getClass();
            this.f193895x = x1.a(d3Var2, strH1);
            if (this.B != null) {
                this.C = "(" + this.B.f233144d + ")";
                return;
            }
            return;
        }
        fs2.w wVar = this.B;
        d3 d3Var3 = this.A;
        Resources resources = context.getResources();
        p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
        String strH12 = d3Var3.h1();
        ((o53.a) u0Var2).getClass();
        String strA = x1.a(d3Var3, strH12);
        int i16 = wVar.f233143c;
        CharSequence charSequenceConcat = null;
        if (i16 == 1) {
            z17 = false;
            resources.getString(R.string.icz);
            z18 = z19;
            z19 = true;
        } else {
            if (i16 != 2) {
                if (i16 == 3) {
                    z19 = true;
                } else {
                    if (i16 != 5) {
                        if (i16 != 6) {
                            if (i16 != 7) {
                                if (i16 == 38) {
                                    rg0.j1.i();
                                    Cursor cursorA = rg0.j1.u().f345459f.a("SELECT memberlist FROM chatroom WHERE chatroomname=?;", new String[]{d3Var3.h1()}, 2);
                                    if (cursorA.moveToFirst()) {
                                        String string = cursorA.getString(0);
                                        cursorA.close();
                                        if (string != null) {
                                            strArrSplit = G.split(string);
                                        }
                                        if (strArrSplit != null && strArrSplit.length > 0) {
                                            this.C = "(" + strArrSplit.length + ")";
                                        }
                                        if (strArrSplit != null && (list = wVar.f233154n) != null) {
                                            charSequenceConcat = TextUtils.concat(resources.getString(R.string.icx), e3.d(context, list, strArrSplit, this.f193897z, com.tencent.mm.plugin.fts.ui.d.f129728e, d3Var3.h1()));
                                        }
                                    } else {
                                        cursorA.close();
                                    }
                                    strArrSplit = null;
                                    if (strArrSplit != null) {
                                        this.C = "(" + strArrSplit.length + ")";
                                    }
                                    if (strArrSplit != null) {
                                        charSequenceConcat = TextUtils.concat(resources.getString(R.string.icx), e3.d(context, list, strArrSplit, this.f193897z, com.tencent.mm.plugin.fts.ui.d.f129728e, d3Var3.h1()));
                                    }
                                }
                                z17 = false;
                                z18 = false;
                            }
                            z19 = true;
                        }
                    }
                    z17 = false;
                    resources.getString(R.string.icz);
                    z18 = z19;
                    z19 = true;
                }
            }
            z17 = true;
            resources.getString(R.string.icz);
            z18 = z19;
            z19 = true;
        }
        if (z19) {
            SpannableString spannableStringE = e(context, strA, is4.a.h(context, R.dimen.f36665h2));
            this.f193895x = spannableStringE;
            this.f193895x = es2.q.d(fs2.i.c(spannableStringE, this.f193897z, z17, z18)).f233078a;
        } else {
            this.f193895x = e(context, strA, is4.a.h(context, R.dimen.f36665h2));
        }
        this.D = charSequenceConcat;
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public c b() {
        return this.E;
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public boolean c() {
        return this.B.f233159s;
    }
}
