package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.autogen.mmdata.rpt.SendFileInWidgetStruct;
import java.util.Vector;

/* loaded from: classes10.dex */
public final class a2 {

    /* renamed from: a, reason: collision with root package name */
    public final SendFileInWidgetStruct f181060a = new SendFileInWidgetStruct();

    /* renamed from: b, reason: collision with root package name */
    public final Vector f181061b = new Vector();

    public final void a(int i16) {
        SendFileInWidgetStruct sendFileInWidgetStruct = this.f181060a;
        if (i16 == 1) {
            sendFileInWidgetStruct.f57269e++;
            return;
        }
        if (i16 == 2) {
            sendFileInWidgetStruct.f57270f++;
        } else if (i16 == 3) {
            sendFileInWidgetStruct.f57271g++;
        } else {
            if (i16 != 4) {
                return;
            }
            sendFileInWidgetStruct.f57280p++;
        }
    }
}
