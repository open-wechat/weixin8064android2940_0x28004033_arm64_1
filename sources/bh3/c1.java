package bh3;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class c1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f15954d;

    /* renamed from: e */
    public final /* synthetic */ String f15955e;

    /* renamed from: f */
    public final /* synthetic */ String f15956f;

    /* renamed from: g */
    public final /* synthetic */ g1 f15957g;

    public c1(g1 g1Var, String str, String str2, String str3) {
        this.f15957g = g1Var;
        this.f15954d = str;
        this.f15955e = str2;
        this.f15956f = str3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f15957g.d(this.f15954d, this.f15955e, this.f15956f);
    }
}
