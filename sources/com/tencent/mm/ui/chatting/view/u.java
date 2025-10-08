package com.tencent.mm.ui.chatting.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.wepicker.RemindTimePicker;

/* loaded from: classes7.dex */
public class u implements l {

    /* renamed from: a, reason: collision with root package name */
    public RemindTimePicker f190394a;

    /* renamed from: b, reason: collision with root package name */
    public o3 f190395b;

    /* renamed from: c, reason: collision with root package name */
    public View f190396c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f190397d;

    /* renamed from: e, reason: collision with root package name */
    public k f190398e;

    /* JADX WARN: Can't wrap try/catch for region: R(10:4|(1:6)(2:7|(1:9)(2:10|(1:12)(13:14|(2:16|(15:98|22|(1:25)|26|(1:28)(11:(1:30)|32|(5:34|94|35|(1:37)(2:38|(1:40)(1:41))|(1:57)(2:53|54))|58|59|96|60|(4:62|(1:64)(1:65)|(4:70|(2:72|(1:74))(1:75)|76|82)|85)(3:77|(2:81|82)|85)|(1:87)|(1:90)|(2:92|93)(1:101))|31|(0)|58|59|96|60|(0)(0)|(0)|(1:90)(0)|(0)(0))(1:21))|99|32|(0)|58|59|96|60|(0)(0)|(0)|(0)(0)|(0)(0))))|13|59|96|60|(0)(0)|(0)|(0)(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x028d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x028e, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMRemindDatePicker", r0, "", new java.lang.Object[0]);
     */
    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x023b A[Catch: Exception -> 0x028d, TryCatch #1 {Exception -> 0x028d, blocks: (B:60:0x0233, B:62:0x023b, B:64:0x0249, B:70:0x025a, B:74:0x0264, B:76:0x0269, B:77:0x0270, B:79:0x027e, B:81:0x0288), top: B:96:0x0233 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0270 A[Catch: Exception -> 0x028d, TryCatch #1 {Exception -> 0x028d, blocks: (B:60:0x0233, B:62:0x023b, B:64:0x0249, B:70:0x025a, B:74:0x0264, B:76:0x0269, B:77:0x0270, B:79:0x027e, B:81:0x0288), top: B:96:0x0233 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public u(android.content.Context r17, java.lang.String r18) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 735
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.view.u.<init>(android.content.Context, java.lang.String):void");
    }

    @Override // com.tencent.mm.ui.chatting.view.l
    public void a(boolean z16) {
    }

    @Override // com.tencent.mm.ui.chatting.view.l
    public void b(k kVar) {
        this.f190398e = kVar;
    }

    @Override // com.tencent.mm.ui.chatting.view.l
    public void hide() {
        o3 o3Var = this.f190395b;
        if (o3Var != null) {
            o3Var.z();
        }
        m2.j("MicroMsg.MMRemindDatePicker", "hide", null);
    }

    @Override // com.tencent.mm.ui.chatting.view.l
    public void show() {
        o3 o3Var = this.f190395b;
        if (o3Var != null) {
            o3Var.A();
        }
        m2.j("MicroMsg.MMRemindDatePicker", "show", null);
    }
}
