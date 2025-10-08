package tk0;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.MagicCardRuntimeKVStruct;

@cv4.b
/* loaded from: classes8.dex */
public final class d0 extends bv4.w implements s {
    public void aa(String type, String subType, String sessionId, String bizName, String frameSetRootPath, String frameSetName, String... extInfoStr) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(subType, "subType");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(frameSetRootPath, "frameSetRootPath");
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        kotlin.jvm.internal.o.g(extInfoStr, "extInfoStr");
        if (((wk0.m) ((wk0.i) n0.c(wk0.i.class))).fa(bizName)) {
            MagicCardRuntimeKVStruct magicCardRuntimeKVStruct = new MagicCardRuntimeKVStruct();
            c0[] c0VarArr = c0.f365094d;
            magicCardRuntimeKVStruct.f56210d = magicCardRuntimeKVStruct.b("bizType", "startupCover", true);
            magicCardRuntimeKVStruct.f56211e = magicCardRuntimeKVStruct.b("type", type, true);
            magicCardRuntimeKVStruct.f56212f = magicCardRuntimeKVStruct.b("subType", subType, true);
            magicCardRuntimeKVStruct.f56213g = magicCardRuntimeKVStruct.b("sessionId", sessionId, true);
            magicCardRuntimeKVStruct.f56214h = magicCardRuntimeKVStruct.b("bizName", bizName, true);
            magicCardRuntimeKVStruct.f56215i = magicCardRuntimeKVStruct.b("frameSetRootPath", frameSetRootPath, true);
            magicCardRuntimeKVStruct.f56216j = magicCardRuntimeKVStruct.b("frameSetName", frameSetName, true);
            if (!(extInfoStr.length == 0)) {
                magicCardRuntimeKVStruct.f56217k = magicCardRuntimeKVStruct.b("extInfoStr1", extInfoStr[0], true);
            }
            if (extInfoStr.length > 1) {
                magicCardRuntimeKVStruct.f56218l = magicCardRuntimeKVStruct.b("extInfoStr2", extInfoStr[1], true);
            }
            if (extInfoStr.length > 2) {
                magicCardRuntimeKVStruct.f56219m = magicCardRuntimeKVStruct.b("extInfoStr3", extInfoStr[2], true);
            }
            magicCardRuntimeKVStruct.k();
            magicCardRuntimeKVStruct.n();
        }
    }

    public void da(String jsapiName, int i16, String str, String bizName) {
        kotlin.jvm.internal.o.g(jsapiName, "jsapiName");
        kotlin.jvm.internal.o.g(bizName, "bizName");
        if (((y33.i) n0.c(y33.i.class)).ah(0.001f)) {
            MagicCardRuntimeKVStruct magicCardRuntimeKVStruct = new MagicCardRuntimeKVStruct();
            c0[] c0VarArr = c0.f365094d;
            magicCardRuntimeKVStruct.f56210d = magicCardRuntimeKVStruct.b("bizType", "jsapiError", true);
            magicCardRuntimeKVStruct.f56211e = magicCardRuntimeKVStruct.b("type", jsapiName, true);
            magicCardRuntimeKVStruct.f56212f = magicCardRuntimeKVStruct.b("subType", String.valueOf(i16), true);
            magicCardRuntimeKVStruct.f56217k = magicCardRuntimeKVStruct.b("extInfoStr1", str, true);
            magicCardRuntimeKVStruct.f56214h = magicCardRuntimeKVStruct.b("bizName", bizName, true);
            magicCardRuntimeKVStruct.k();
            magicCardRuntimeKVStruct.n();
        }
    }
}
