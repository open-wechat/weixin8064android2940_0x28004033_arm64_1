package o62;

import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.LinkedList;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import qb2.m4;
import wq4.jo1;
import wq4.tf1;
import wq4.th1;
import wq4.wc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class e0 {

    /* renamed from: b */
    public static int f316825b = 1;

    /* renamed from: c */
    public static boolean f316826c;

    /* renamed from: e */
    public static int f316828e;

    /* renamed from: f */
    public static long f316829f;

    /* renamed from: a */
    public static final e0 f316824a = new e0();

    /* renamed from: d */
    public static final oh5.g f316827d = oh5.h.a(d0.f316819d);

    public final tf1 a(tf1 tf1Var) {
        kotlin.jvm.internal.o.g(tf1Var, "<this>");
        tf1 tf1Var2 = new tf1();
        tf1Var2.set(0, Integer.valueOf(tf1Var.getInteger(0)));
        tf1Var2.set(1, tf1Var.getString(1));
        tf1Var2.set(2, Integer.valueOf(tf1Var.getInteger(2)));
        tf1Var2.set(3, tf1Var.getString(3));
        tf1Var2.set(4, tf1Var.getString(4));
        tf1Var2.set(5, Integer.valueOf(tf1Var.getInteger(5)));
        return tf1Var2;
    }

    public final m4 b() {
        xa1 xa1Var = new xa1();
        xa1Var.set(1, 20013);
        wc1 wc1Var = new wc1();
        wc1Var.set(6, "12345");
        wc1Var.set(1, 2);
        jo1 jo1Var = new jo1();
        jo1Var.set(2, "http://dldir1v6.qq.com/weixin/checkresupdate/fans_54fc0cc071084cc1b7767055fe901823.png");
        wc1Var.set(3, jo1Var);
        xa1Var.set(4, j42.b.a(wc1Var));
        th1 th1Var = new th1();
        LinkedList linkedList = new LinkedList();
        tf1 tf1Var = new tf1();
        tf1Var.set(0, 2);
        tf1Var.set(4, "\u9001\u793c\u7269\u4ed4\u6765\u4e86");
        tf1Var.set(2, Integer.valueOf(f316825b + 1));
        f316825b = ((Random) ((oh5.n) f316827d).getValue()).nextInt(100);
        linkedList.add(tf1Var);
        th1Var.set(11, linkedList);
        FinderContact finderContact = new FinderContact();
        finderContact.setNickname("\u9001\u793c\u7684\u5927\u738b\u53eb\u6765\u6765\u5de1\u5c71");
        finderContact.setUsername(((k00.f) ((l00.e) n0.c(l00.e.class))).sa(a3.f181960a));
        th1Var.set(0, finderContact);
        xa1Var.set(13, th1Var);
        return new m4(xa1Var);
    }

    public final oh5.l c(String str) {
        Matcher matcher = Pattern.compile("(.*?)\u7c89\u4e1d\u56e2\u5f39\u5e55(\\d+)\u7ea7(.*?)").matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(2);
            kotlin.jvm.internal.o.f(strGroup, "group(...)");
            return new oh5.l(4, Integer.valueOf(Integer.parseInt(strGroup)));
        }
        Matcher matcher2 = Pattern.compile("(.*?)\u7b49\u7ea7\u5f39\u5e55(\\d+)\u7ea7(.*?)").matcher(str);
        if (!matcher2.matches()) {
            return new oh5.l(0, -1);
        }
        String strGroup2 = matcher2.group(2);
        kotlin.jvm.internal.o.f(strGroup2, "group(...)");
        return new oh5.l(2, Integer.valueOf(Integer.parseInt(strGroup2)));
    }
}
