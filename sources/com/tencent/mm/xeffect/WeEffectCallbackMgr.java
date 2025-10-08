package com.tencent.mm.xeffect;

import gl.d4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import wk5.i0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0015\u0010\u0016J8\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0007J \u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002R0\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\u0010j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f`\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/xeffect/WeEffectCallbackMgr;", "", "", "ptr", d4.COL_ID, "", "status", "playedTime", "maxPlayTime", "instanceId", "Loh5/f0;", "dispatch", "Lcom/tencent/mm/xeffect/IWeEffectCallback;", "callback", "setCallback", "clearCallback", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "callbackMap", "Ljava/util/HashMap;", "<init>", "()V", "renderlib_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class WeEffectCallbackMgr {
    public static final WeEffectCallbackMgr INSTANCE = new WeEffectCallbackMgr();
    private static final HashMap<String, IWeEffectCallback> callbackMap = new HashMap<>();

    private WeEffectCallbackMgr() {
    }

    public static final void dispatch(long j16, long j17, int i16, int i17, int i18, int i19) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append('-');
        sb6.append(j17);
        IWeEffectCallback iWeEffectCallback = callbackMap.get(sb6.toString());
        if (iWeEffectCallback != null) {
            iWeEffectCallback.a(i16, i17, i18, i19);
        }
    }

    public final void clearCallback(long j16) {
        Iterator<Map.Entry<String, IWeEffectCallback>> it = callbackMap.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(j16);
            sb6.append('-');
            if (i0.x(key, sb6.toString(), false, 2, null)) {
                it.remove();
            }
        }
    }

    public final void setCallback(long j16, long j17, IWeEffectCallback iWeEffectCallback) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append('-');
        sb6.append(j17);
        String string = sb6.toString();
        if (iWeEffectCallback == null) {
            callbackMap.remove(string);
        } else {
            callbackMap.put(string, iWeEffectCallback);
        }
    }
}
