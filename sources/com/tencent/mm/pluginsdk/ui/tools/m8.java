package com.tencent.mm.pluginsdk.ui.tools;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class m8 {

    /* renamed from: a, reason: collision with root package name */
    public static final List f181330a = new ArrayList();

    public static void a(l8 l8Var) {
        if (l8Var != null) {
            l8Var.getName();
            List list = f181330a;
            if (((ArrayList) list).contains(l8Var)) {
                return;
            }
            ((ArrayList) list).add(l8Var);
        }
    }
}
