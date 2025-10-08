package com.tencent.mm.vfs;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.stubs.logger.Log;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.Map;

/* loaded from: classes6.dex */
public final class k3 implements w5 {

    /* renamed from: a, reason: collision with root package name */
    public final String f199713a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f199714b;

    public k3(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        this.f199713a = id6;
        this.f199714b = true;
    }

    @Override // com.tencent.mm.vfs.w5
    public void a(q2 fs5, int i16, Map p16) {
        String str;
        kotlin.jvm.internal.o.g(fs5, "fs");
        kotlin.jvm.internal.o.g(p16, "p");
        if (this.f199714b) {
            Object obj = p16.get("op");
            String strValueOf = (String) f7.f199627b.get(obj);
            if (strValueOf == null) {
                strValueOf = String.valueOf(obj);
            }
            String str2 = kotlin.jvm.internal.o.b(p16.get("ok"), Boolean.TRUE) ? "ok" : StateEvent.ProcessResult.FAILED;
            Object obj2 = p16.get(ConstantsKinda.INTENT_LITEAPP_PATH);
            Object obj3 = p16.get("targetFS");
            Object obj4 = p16.get("targetPath");
            String str3 = this.f199713a;
            if (obj3 == null) {
                str = "[" + str3 + "] (" + strValueOf + ") " + obj2 + " : " + str2;
            } else {
                str = "[" + str3 + "] (" + strValueOf + ") " + obj2 + " -> " + obj4 + '(' + obj3 + ") : " + str2;
            }
            Log.i("VFS.AccessLog", str);
        }
    }
}
