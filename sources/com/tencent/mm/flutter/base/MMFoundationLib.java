package com.tencent.mm.flutter.base;

import bd0.s1;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.ca;
import dz0.fa;
import dz0.ha;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/flutter/base/MMFoundationLib;", "", "<init>", "()V", "Companion", "bd0/s1", "mm_foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class MMFoundationLib {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static s1 exceptionReporter;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/flutter/base/MMFoundationLib$Companion;", "", "", "info", "Loh5/f0;", "reportException", "mm_foundation_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        public Companion(i iVar) {
        }

        public final void reportException(String str) {
            if (MMFoundationLib.exceptionReporter != null) {
                m2.j("MicroMsg.FlutterEngineService", "reportException " + str, null);
                fa faVar = ha.f217208g;
                if (str == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(str);
                boolean zOptBoolean = jSONObject.optBoolean("killSelf");
                String strOptString = jSONObject.optString("error");
                String strOptString2 = jSONObject.optString("stackTrace");
                String strOptString3 = jSONObject.optString("pageName");
                String strOptString4 = jSONObject.optString("widgetInformation");
                String strOptString5 = jSONObject.optString("lastBuildWidget");
                String strOptString6 = jSONObject.optString("lastSetStateStack");
                if (zOptBoolean) {
                    faVar.b(zOptBoolean, strOptString, strOptString2, strOptString3, 0L, strOptString4, strOptString5, strOptString6);
                } else {
                    faVar.c(zOptBoolean, strOptString, strOptString2, strOptString3, 0L, strOptString4, strOptString5, strOptString6);
                }
                if (zOptBoolean) {
                    m2.e("MicroMsg.FlutterFoundationCrashPlugin", "FlutterCrashContent: " + strOptString + ", stack:" + strOptString2, null);
                    m2.c();
                    m2.a();
                    throw new ca(strOptString);
                }
            }
        }
    }

    private static final void reportException(String str) {
        INSTANCE.reportException(str);
    }
}
