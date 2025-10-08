package com.tencent.xweb;

import com.tencent.xweb.pinus.PSCoreWrapper;
import gg5.w3;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class p2 {

    /* renamed from: a, reason: collision with root package name */
    public static w f204359a;

    /* renamed from: b, reason: collision with root package name */
    public static final List f204360b = new ArrayList();

    public static boolean a(String str) throws NoSuchMethodException, SecurityException {
        w wVar = f204359a;
        if (wVar == null) {
            w3.g("XWebPreferences", "getBooleanValue, web preferences not set, key:" + str);
            return false;
        }
        bg5.f fVar = (bg5.f) wVar;
        fVar.a();
        try {
            return ((Boolean) fVar.f15753f.b(str)).booleanValue();
        } catch (UnsupportedOperationException e16) {
            if (fVar.f15748a == null) {
                throw new RuntimeException("Crosswalk's APIs are not ready yet");
            }
            PSCoreWrapper.handleRuntimeError(e16);
            return false;
        }
    }

    public static String b(String str) throws NoSuchMethodException, SecurityException {
        w wVar = f204359a;
        if (wVar == null) {
            w3.g("XWebPreferences", "getStringValue, web preferences not set, key:" + str);
            return null;
        }
        bg5.f fVar = (bg5.f) wVar;
        fVar.a();
        try {
            return (String) fVar.f15755h.b(str);
        } catch (UnsupportedOperationException e16) {
            if (fVar.f15748a == null) {
                throw new RuntimeException("Crosswalk's APIs are not ready yet");
            }
            PSCoreWrapper.handleRuntimeError(e16);
            return null;
        }
    }

    public static void c(String str, String str2) throws NoSuchMethodException, SecurityException {
        w wVar = f204359a;
        if (wVar == null) {
            w3.g("XWebPreferences", "setValue, web preferences not set, key:" + str);
            return;
        }
        bg5.f fVar = (bg5.f) wVar;
        fVar.a();
        try {
            fVar.f15751d.b(str, str2);
        } catch (UnsupportedOperationException e16) {
            if (fVar.f15748a == null) {
                throw new RuntimeException("Crosswalk's APIs are not ready yet");
            }
            PSCoreWrapper.handleRuntimeError(e16);
        }
    }

    public static void d(String str, boolean z16) throws NoSuchMethodException, SecurityException {
        w wVar = f204359a;
        if (wVar == null) {
            w3.g("XWebPreferences", "setValue, web preferences not set, key:" + str);
            return;
        }
        bg5.f fVar = (bg5.f) wVar;
        fVar.a();
        try {
            fVar.f15749b.b(str, Boolean.valueOf(z16));
        } catch (UnsupportedOperationException e16) {
            if (fVar.f15748a == null) {
                throw new RuntimeException("Crosswalk's APIs are not ready yet");
            }
            PSCoreWrapper.handleRuntimeError(e16);
        }
    }
}
