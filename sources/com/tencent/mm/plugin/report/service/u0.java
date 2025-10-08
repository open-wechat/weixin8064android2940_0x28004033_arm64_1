package com.tencent.mm.plugin.report.service;

import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import nt0.kc;
import wq4.wi6;

/* loaded from: classes6.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f148978d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f148979e;

    public u0(int i16, int i17) {
        this.f148978d = i16;
        this.f148979e = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wi6 wi6Var;
        String str;
        String str2;
        long jE = kc.e();
        c1 c1Var = c1.f148820a;
        StringBuilder sb6 = new StringBuilder();
        int i16 = this.f148978d;
        sb6.append(i16);
        sb6.append('_');
        int i17 = this.f148979e;
        sb6.append(i17);
        if (c1.f148825f.contains(sb6.toString()) || c1.a(c1Var, i16, i17)) {
            LinkedList<wi6> user_data_list = c1Var.d().f415139d;
            kotlin.jvm.internal.o.f(user_data_list, "user_data_list");
            wi6Var = null;
            for (wi6 wi6Var2 : user_data_list) {
                if (wi6Var2.f413462e == i16 && wi6Var2.f413461d == i17) {
                    wi6Var = wi6Var2;
                }
            }
        } else {
            wi6Var = null;
        }
        if (wi6Var == null) {
            wi6Var = new wi6();
            wi6Var.f413462e = i16;
            wi6Var.f413461d = i17;
            wi6Var.f413463f = jE;
            wi6Var.f413464g = 0;
            c1.f148820a.d().f415139d.add(wi6Var);
        }
        c1 c1Var2 = c1.f148820a;
        if (c1.a(c1Var2, i16, i17)) {
            wi6Var.f413464g = 0;
        }
        wi6Var.f413464g++;
        StringBuilder sb7 = new StringBuilder("op, businessType:");
        switch (i16) {
            case 1:
                str = "\u6ce8\u518c";
                break;
            case 2:
                str = "\u767b\u5f55";
                break;
            case 3:
                str = "\u804a\u5929";
                break;
            case 4:
                str = "\u4e2a\u4eba\u4fe1\u606f";
                break;
            case 5:
                str = "\u89c6\u9891\u53f7";
                break;
            case 6:
                str = "\u5fae\u4fe1\u6e38\u620f";
                break;
            case 7:
                str = "\u770b\u4e00\u770b";
                break;
            case 8:
                str = "\u5c0f\u7a0b\u5e8f";
                break;
            case 9:
                str = "\u72b6\u6001";
                break;
            case 10:
                str = "\u5fae\u4fe1\u8fd0\u52a8";
                break;
            case 11:
                str = "\u516c\u4f17\u53f7";
                break;
            case 12:
                str = "\u670b\u53cb\u5708";
                break;
            case 13:
                str = "\u901a\u8baf\u5f55";
                break;
            case 14:
                str = "\u5361\u5305";
                break;
            case 15:
                str = "\u5fae\u4fe1\u8c46";
                break;
            case 16:
            case 23:
            default:
                str = "Unknown";
                break;
            case 17:
                str = "\u9644\u8fd1\u7684\u4eba";
                break;
            case 18:
                str = "\u96f7\u8fbe";
                break;
            case 19:
                str = "\u6447\u4e00\u6447";
                break;
            case 20:
                str = "\u626b\u4e00\u626b";
                break;
            case 21:
                str = "\u641c\u4e00\u641c";
                break;
            case 22:
                str = "\u5176\u5b83";
                break;
            case 24:
                str = "\u8bbe\u7f6e";
                break;
        }
        sb7.append(str);
        sb7.append('(');
        sb7.append(i16);
        sb7.append("), dataType:");
        switch (i17) {
            case 1:
                str2 = "\u5fae\u4fe1\u6635\u79f0";
                break;
            case 2:
                str2 = "\u5fae\u4fe1\u5934\u50cf";
                break;
            case 3:
                str2 = "\u5fae\u4fe1\u7ed1\u5b9a\u624b\u673a\u53f7";
                break;
            case 4:
                str2 = "\u5fae\u4fe1\u4e2a\u4eba\u8d44\u6599\u6027\u522b";
                break;
            case 5:
                str2 = "\u5fae\u4fe1\u4e2a\u4eba\u8d44\u6599\u5730\u533a";
                break;
            case 6:
                str2 = "\u5fae\u4fe1\u4e2a\u6027\u7b7e\u540d";
                break;
            case 7:
                str2 = "\u5fae\u4fe1\u4e2a\u4eba\u8d44\u6599\u5730\u5740";
                break;
            case 8:
                str2 = "\u8bbe\u5907\u540d\u79f0";
                break;
            case 9:
                str2 = "\u8bbe\u5907\u7c7b\u578b";
                break;
            case 10:
                str2 = "\u4f4d\u7f6e\u4fe1\u606f";
                break;
            case 11:
                str2 = "\u56fe\u7247\u4fe1\u606f";
                break;
            case 12:
                str2 = "\u5fae\u4fe1\u8fd0\u52a8\u6b65\u6570";
                break;
            case 13:
                str2 = "\u89c6\u9891\u53f7\u540d\u5b57";
                break;
            case 14:
                str2 = "\u89c6\u9891\u53f7\u5934\u50cf";
                break;
            case 15:
                str2 = "\u89c6\u9891\u53f7\u6027\u522b";
                break;
            case 16:
                str2 = "\u89c6\u9891\u53f7\u5730\u533a";
                break;
            case 17:
                str2 = "\u89c6\u9891\u53f7\u7b80\u4ecb";
                break;
            case 18:
                str2 = "\u89c6\u9891\u53f7\u5c01\u9762";
                break;
            case 19:
                str2 = "\u89c6\u9891\u53f7\u8ba4\u8bc1\u4fe1\u606f";
                break;
            case 20:
                str2 = "\u89c6\u9891\u53f7\u9ed1\u540d\u5355";
                break;
            case 21:
                str2 = "\u89c6\u9891\u53f7\u7ed1\u5b9a\u7684\u516c\u4f17\u53f7\uff08H5\uff09";
                break;
            case 22:
                str2 = "\u89c6\u9891\u53f7\u7ed1\u5b9a\u7684\u4f01\u4e1a\u5fae\u4fe1\uff08H5\uff09";
                break;
            case 23:
                str2 = "\u5fae\u4fe1\u6e38\u620f\u5934\u50cf";
                break;
            case 24:
                str2 = "\u5fae\u4fe1\u6e38\u620f\u6635\u79f0";
                break;
            case 25:
                str2 = "\u5fae\u4fe1\u6e38\u620f\u751f\u6d3b\u7167";
                break;
            case 26:
                str2 = "\u5fae\u4fe1\u6e38\u620f\u7b7e\u540d";
                break;
            case 27:
                str2 = "\u5fae\u4fe1\u6e38\u620f\u6027\u522b";
                break;
            case 28:
                str2 = "\u5fae\u4fe1\u6e38\u620f\u751f\u65e5";
                break;
            case 29:
                str2 = "\u5fae\u4fe1\u6e38\u620f\u5730\u533a";
                break;
            case 30:
                str2 = "\u5fae\u4fe1\u6e38\u620f\u9886\u53d6\u798f\u5229\u59d3\u540d";
                break;
            case 31:
                str2 = "\u5fae\u4fe1\u6e38\u620f\u9886\u53d6\u798f\u5229\u624b\u673a\u53f7";
                break;
            case 32:
                str2 = "\u5fae\u4fe1\u6e38\u620f\u9886\u53d6\u798f\u5229\u5730\u5740";
                break;
            case 33:
                str2 = "\u63a8\u8350\u901a\u8baf\u5f55\u670b\u53cb(\u624b\u673a\u8054\u7cfb\u4eba)";
                break;
            default:
                str2 = Platform.UNKNOWN;
                break;
        }
        sb7.append(str2);
        sb7.append('(');
        sb7.append(i17);
        sb7.append("), count:");
        sb7.append(wi6Var.f413464g);
        sb7.append(", stack\uff1a");
        boolean z16 = x8.f182599a;
        sb7.append(new c4());
        m2.j("MicroMsg.UserDataOperationReporter", sb7.toString(), null);
        c1Var2.f();
    }
}
