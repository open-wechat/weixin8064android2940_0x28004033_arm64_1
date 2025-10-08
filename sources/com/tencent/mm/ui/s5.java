package com.tencent.mm.ui;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.kr2;

/* loaded from: classes9.dex */
public class s5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f196577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderIconViewTipPreference f196578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f196579f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f196580g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f196581h;

    public s5(FindMoreFriendsUI findMoreFriendsUI, int i16, FinderIconViewTipPreference finderIconViewTipPreference, boolean z16, boolean z17) {
        this.f196581h = findMoreFriendsUI;
        this.f196577d = i16;
        this.f196578e = finderIconViewTipPreference;
        this.f196579f = z16;
        this.f196580g = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        kr2 kr2Var = new kr2();
        kr2Var.f403372d = this.f196577d;
        List list = FindMoreFriendsUI.K1;
        FindMoreFriendsUI findMoreFriendsUI = this.f196581h;
        findMoreFriendsUI.getClass();
        int iGa = ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).ga() % 2;
        String str = iGa != 0 ? iGa != 1 ? "" : "\u5929\u5929\u5411\u4e0a\u9ec4\u6cb3" : "\u5929\u5929\u5411\u4e0a\u9ec4\u6cb3\u4e4b\u6c34\u5929\u4e0a\u6765\u5954\u6765\u5929\u5929\u5411\u4e0a";
        kr2Var.f403374f = str.substring(0, findMoreFriendsUI.H1.nextInt(str.length()));
        findMoreFriendsUI.getClass();
        kr2Var.f403375g = ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).ga() != 4 ? "http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0" : "";
        findMoreFriendsUI.getClass();
        kr2Var.f403373e = 178;
        LinkedList linkedList = kr2Var.f403381p;
        findMoreFriendsUI.getClass();
        ArrayList arrayList = new ArrayList();
        int iGa2 = ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).ga();
        if (iGa2 == 5) {
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
        } else if (iGa2 == 6) {
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
        } else if (iGa2 == 7) {
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
        } else if (iGa2 == 8) {
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
        } else {
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
            arrayList.add("http://wx.qlogo.cn/finderhead/Q3auHgzwzM7n3ckWMDzB3NicngLXjxuAygzY13aAT8Wle00nibjiaBFHA/0");
        }
        linkedList.addAll(arrayList);
        this.f196581h.e0(kr2Var, this.f196578e, this.f196579f, ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().f0(), this.f196580g, null);
    }
}
