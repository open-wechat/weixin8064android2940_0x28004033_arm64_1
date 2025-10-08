package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes7.dex */
public class e7 {

    /* renamed from: a, reason: collision with root package name */
    public final vv1.d f93902a;

    /* renamed from: b, reason: collision with root package name */
    public final int f93903b;

    /* renamed from: c, reason: collision with root package name */
    public int f93904c;

    public e7(int i16, int i17, String str, String str2, vv1.d dVar, c7 c7Var) {
        this.f93903b = i16;
        this.f93904c = i17;
        if (i16 != 0) {
            if (dVar != null) {
                this.f93902a = dVar;
                return;
            }
            vv1.d dVar2 = new vv1.d();
            dVar2.field_username = str2;
            dVar2.field_appusername = str;
            dVar2.field_ranknum = 0;
            dVar2.field_selfLikeState = 0;
            dVar2.field_rankID = "";
            dVar2.field_likecount = 0;
            dVar2.field_score = 0;
            this.f93902a = dVar2;
        }
    }

    public String toString() {
        String str;
        String str2 = "{ view type: " + this.f93903b + " display flag: " + this.f93904c;
        vv1.d dVar = this.f93902a;
        if (dVar != null) {
            str = str2 + dVar.toString();
        } else {
            str = str2 + " mExdeviceRankInfo is null";
        }
        return str + "}";
    }
}
