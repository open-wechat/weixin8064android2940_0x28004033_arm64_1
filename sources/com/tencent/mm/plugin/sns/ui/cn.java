package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public class cn implements en {

    /* renamed from: a, reason: collision with root package name */
    public final String f158317a;

    /* renamed from: b, reason: collision with root package name */
    public final List f158318b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.storage.y2 f158319c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f158320d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsSettingUI f158321e;

    public cn(SnsSettingUI snsSettingUI, String str, com.tencent.mm.storage.y2 y2Var, List list, Object obj) {
        this.f158321e = snsSettingUI;
        this.f158317a = "";
        this.f158318b = null;
        this.f158319c = null;
        this.f158320d = null;
        this.f158317a = str;
        this.f158319c = y2Var;
        this.f158318b = list;
        this.f158320d = obj;
    }

    @Override // com.tencent.mm.plugin.sns.ui.en
    public String a() {
        SnsMethodCalculate.markStartTimeMs(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceItem");
        SnsMethodCalculate.markEndTimeMs(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceItem");
        return this.f158317a;
    }

    @Override // com.tencent.mm.plugin.sns.ui.en
    public void b(View view) {
        SnsMethodCalculate.markStartTimeMs("showAlert", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceItem");
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        int i16 = 0;
        while (true) {
            List list = this.f158318b;
            if (i16 >= list.size()) {
                tw4.e1.c(this.f158321e, "", linkedList, linkedList2, "", new bn(this));
                SnsMethodCalculate.markEndTimeMs("showAlert", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceItem");
                return;
            } else {
                linkedList.add((String) list.get(i16));
                linkedList2.add(Integer.valueOf(i16));
                i16++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    @Override // com.tencent.mm.plugin.sns.ui.en
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String value() {
        /*
            r11 = this;
            java.lang.String r0 = "value"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ChoiceItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.Object r2 = r11.f158320d
            boolean r3 = r2 instanceof int[]
            com.tencent.mm.storage.y2 r4 = r11.f158319c
            r5 = 0
            java.util.List r6 = r11.f158318b
            if (r3 == 0) goto L49
            boolean r3 = rg0.j1.a()
            if (r3 == 0) goto L89
            rg0.b0 r3 = rg0.j1.u()
            com.tencent.mm.storage.r2 r3 = r3.d()
            int r3 = r3.r(r4, r5)
            java.lang.Object r4 = r6.get(r5)
            java.lang.String r4 = (java.lang.String) r4
        L2b:
            r7 = r2
            int[] r7 = (int[]) r7
            int r7 = r7.length
            if (r5 >= r7) goto L8b
            r7 = r2
            int[] r7 = (int[]) r7
            r7 = r7[r5]
            if (r3 != r7) goto L46
            int r7 = r6.size()
            if (r5 >= r7) goto L46
            java.lang.Object r2 = r6.get(r5)
            r4 = r2
            java.lang.String r4 = (java.lang.String) r4
            goto L8b
        L46:
            int r5 = r5 + 1
            goto L2b
        L49:
            boolean r3 = r2 instanceof long[]
            if (r3 == 0) goto L89
            boolean r3 = rg0.j1.a()
            if (r3 == 0) goto L89
            rg0.b0 r3 = rg0.j1.u()
            com.tencent.mm.storage.r2 r3 = r3.d()
            r7 = 0
            long r3 = r3.t(r4, r7)
            java.lang.Object r7 = r6.get(r5)
            java.lang.String r7 = (java.lang.String) r7
        L67:
            r8 = r2
            long[] r8 = (long[]) r8
            int r8 = r8.length
            if (r5 >= r8) goto L87
            r8 = r2
            long[] r8 = (long[]) r8
            r9 = r8[r5]
            int r8 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r8 != 0) goto L84
            int r8 = r6.size()
            if (r5 >= r8) goto L84
            java.lang.Object r2 = r6.get(r5)
            r4 = r2
            java.lang.String r4 = (java.lang.String) r4
            goto L8b
        L84:
            int r5 = r5 + 1
            goto L67
        L87:
            r4 = r7
            goto L8b
        L89:
            java.lang.String r4 = ""
        L8b:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.cn.value():java.lang.String");
    }
}
