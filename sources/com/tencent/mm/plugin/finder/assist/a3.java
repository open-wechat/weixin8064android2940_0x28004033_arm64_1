package com.tencent.mm.plugin.finder.assist;

import android.content.Intent;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.go1;
import wq4.ny2;
import wq4.sx2;
import wq4.zw2;

/* loaded from: classes.dex */
public final class a3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f96511a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f96512b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f96513c;

    public a3(Intent intent, String str, String str2, int i16) {
        this.f96511a = intent;
        this.f96512b = str;
        this.f96513c = str2;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        ny2 ny2Var;
        String string;
        String string2;
        LinkedList list;
        Object next;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            go1 go1Var = (go1) fVar.f66523d;
            String str = this.f96513c;
            if (go1Var == null || (list = go1Var.getList(1)) == null) {
                ny2Var = null;
            } else {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    zw2 zw2Var = (zw2) ((ny2) next).getCustom(1);
                    if (kotlin.jvm.internal.o.b(zw2Var != null ? zw2Var.getString(0) : null, str)) {
                        break;
                    }
                }
                ny2Var = (ny2) next;
            }
            if ((ny2Var != null ? (sx2) ny2Var.getCustom(3) : null) == null) {
                b3 b3Var = b3.f96532a;
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderGameLiveUtil", "detail null", null);
            } else {
                b3 b3Var2 = b3.f96532a;
                StringBuilder sb6 = new StringBuilder("jumpGamePostUI ");
                zw2 zw2Var2 = (zw2) ny2Var.getCustom(1);
                sb6.append(zw2Var2 != null ? zw2Var2.getString(1) : null);
                sb6.append(", ");
                zw2 zw2Var3 = (zw2) ny2Var.getCustom(1);
                sb6.append(zw2Var3 != null ? zw2Var3.getString(4) : null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLiveUtil", sb6.toString(), null);
                sx2 sx2Var = (sx2) ny2Var.getCustom(3);
                String str2 = "";
                if (sx2Var == null || (string = sx2Var.getString(1)) == null) {
                    string = "";
                }
                sx2 sx2Var2 = (sx2) ny2Var.getCustom(3);
                if (sx2Var2 != null && (string2 = sx2Var2.getString(0)) != null) {
                    str2 = string2;
                }
                Intent intent = this.f96511a;
                intent.putExtra("COVER_URL", string);
                intent.putExtra("DESC", str2);
                intent.putExtra("TICKET", this.f96512b);
                intent.putExtra("APPID", str);
                intent.putExtra("POST_FROM_SCENE", 0);
                intent.putExtra("GameUserInfo", ny2Var.toByteArray());
                intent.addFlags(536870912);
                b3.f96532a.k(intent);
            }
        } else {
            b3 b3Var3 = b3.f96532a;
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderGameLiveUtil", "CgiFinderLiveGetUserGameConfig failed.", null);
        }
        return oh5.f0.f319900a;
    }
}
