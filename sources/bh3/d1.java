package bh3;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class d1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f15966d;

    /* renamed from: e */
    public final /* synthetic */ String f15967e;

    /* renamed from: f */
    public final /* synthetic */ g1 f15968f;

    public d1(g1 g1Var, String str, String str2) {
        this.f15968f = g1Var;
        this.f15966d = str;
        this.f15967e = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        g1.a(this.f15968f, this.f15966d, this.f15967e, "", "");
    }
}
