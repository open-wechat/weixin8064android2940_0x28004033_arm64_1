package com.tencent.mm.storage;

import android.content.ContentValues;
import android.database.Cursor;

/* loaded from: classes13.dex */
public final class b7 extends ht4.l0 {

    /* renamed from: d */
    public static final b7 f183256d = new b7();

    /* renamed from: e */
    public static final String[] f183257e = {"*", "rowid"};

    /* renamed from: f */
    public static final xu4.a0 f183258f;

    static {
        xu4.a0 a0Var = rg0.j1.u().f345459f;
        kotlin.jvm.internal.o.d(a0Var);
        f183258f = a0Var;
    }

    public b7() {
        super(rg0.j1.u().f345459f, vj.l6.f383169p1, "FunctionMsgItem", new String[]{"CREATE INDEX IF NOT EXISTS functionIdIndex ON FunctionMsgItem(functionmsgid)"});
    }

    public final void G0(String functionMsgId, vj.l6 newFunctionMsgItem) {
        wq4.b4 b4Var;
        kotlin.jvm.internal.o.g(functionMsgId, "functionMsgId");
        kotlin.jvm.internal.o.g(newFunctionMsgItem, "newFunctionMsgItem");
        com.tencent.mm.sdk.platformtools.m2.j("FunctionMsg.FunctionMsgStorage", "updateByFunctionMsgId, functionMsgId: %s", functionMsgId);
        vj.l6 l6VarX0 = x0(functionMsgId);
        if (l6VarX0 != null) {
            try {
                Object[] objArr = new Object[3];
                objArr[0] = functionMsgId;
                objArr[1] = Boolean.valueOf(newFunctionMsgItem.field_addMsg == null);
                objArr[2] = Boolean.valueOf(l6VarX0.field_addMsg == null);
                com.tencent.mm.sdk.platformtools.m2.j("FunctionMsg.FunctionMsgStorage", "updateByFunctionMsgId, functionMsgId: %s, newFunctionMsgItem.msgContent==null: %s,oldFunctionMsgItem.msgContent==null: %s", objArr);
                ContentValues contentValuesConvertTo = newFunctionMsgItem.convertTo();
                if (contentValuesConvertTo.get("addMsg") == null && (b4Var = l6VarX0.field_addMsg) != null) {
                    kotlin.jvm.internal.o.d(b4Var);
                    contentValuesConvertTo.put("addMsg", b4Var.toByteArray());
                }
                com.tencent.mm.sdk.platformtools.m2.j("FunctionMsg.FunctionMsgStorage", "updateByFunctionMsgId, ret: %s", Integer.valueOf(f183258f.e("FunctionMsgItem", contentValuesConvertTo, "functionmsgid=?", new String[]{functionMsgId})));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("FunctionMsg.FunctionMsgStorage", "updateByFunctionMsgId error: %s", e16.getMessage());
            }
        }
    }

    public final vj.l6 x0(String functionMsgId) {
        kotlin.jvm.internal.o.g(functionMsgId, "functionMsgId");
        if (com.tencent.mm.sdk.platformtools.x8.K0(functionMsgId)) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FunctionMsg.FunctionMsgStorage", "getByFunctionMsgId, functionMsgId: %s", functionMsgId);
        Cursor cursorK = f183258f.k("FunctionMsgItem", f183257e, "functionmsgid=?", new String[]{functionMsgId}, null, null, null, 2);
        try {
            kotlin.jvm.internal.o.d(cursorK);
            if (!cursorK.moveToFirst()) {
                ai5.b.a(cursorK, null);
                return null;
            }
            vj.l6 l6Var = new vj.l6();
            l6Var.convertFrom(cursorK);
            ai5.b.a(cursorK, null);
            return l6Var;
        } finally {
        }
    }
}
