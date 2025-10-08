package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.database.Cursor;
import android.widget.TextView;

/* loaded from: classes7.dex */
public class ub extends com.tencent.mm.ui.r9 {

    /* renamed from: o, reason: collision with root package name */
    public final Context f61560o;

    /* renamed from: p, reason: collision with root package name */
    public final String f61561p;

    /* renamed from: q, reason: collision with root package name */
    public final String f61562q;

    /* renamed from: r, reason: collision with root package name */
    public int f61563r;

    /* renamed from: s, reason: collision with root package name */
    public final int f61564s;

    /* renamed from: t, reason: collision with root package name */
    public final com.tencent.mm.storage.e2 f61565t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ SelectedMemberChattingRecordUI f61566u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub(SelectedMemberChattingRecordUI selectedMemberChattingRecordUI, Context context, String str, String str2, int i16) {
        super(context, new com.tencent.mm.storage.i8());
        this.f61566u = selectedMemberChattingRecordUI;
        this.f61563r = -1;
        this.f61564s = -1;
        this.f61560o = context;
        this.f61564s = i16;
        this.f61561p = str;
        this.f61562q = str2;
        this.f61565t = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().g1(selectedMemberChattingRecordUI.f61063i);
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) obj;
        if (i8Var == null) {
            i8Var = new com.tencent.mm.storage.i8();
        }
        i8Var.convertFrom(cursor);
        return i8Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x034f A[PHI: r2
  0x034f: PHI (r2v70 java.lang.String) = 
  (r2v50 java.lang.String)
  (r2v58 java.lang.String)
  (r2v58 java.lang.String)
  (r2v58 java.lang.String)
  (r2v72 java.lang.String)
  (r2v72 java.lang.String)
  (r2v72 java.lang.String)
 binds: [B:85:0x02ee, B:60:0x0240, B:62:0x0244, B:64:0x024e, B:28:0x0112, B:30:0x0116, B:32:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0209 A[PHI: r1
  0x0209: PHI (r1v138 java.lang.String) = 
  (r1v23 java.lang.String)
  (r1v26 java.lang.String)
  (r1v29 java.lang.String)
  (r1v32 java.lang.String)
  (r1v37 java.lang.String)
  (r1v40 java.lang.String)
  (r1v59 java.lang.String)
  (r1v94 java.lang.String)
  (r1v96 java.lang.String)
  (r1v98 java.lang.String)
  (r1v100 java.lang.String)
  (r1v102 java.lang.String)
  (r1v104 java.lang.String)
  (r1v107 java.lang.String)
  (r1v131 java.lang.String)
  (r1v131 java.lang.String)
  (r1v131 java.lang.String)
  (r1v140 java.lang.String)
  (r1v140 java.lang.String)
 binds: [B:220:0x0623, B:219:0x0612, B:218:0x0601, B:217:0x05f0, B:206:0x05c0, B:205:0x05af, B:128:0x03c4, B:112:0x0346, B:111:0x033d, B:109:0x0332, B:108:0x0329, B:106:0x031e, B:105:0x0315, B:102:0x030f, B:46:0x01b4, B:48:0x01b8, B:50:0x01c3, B:40:0x0170, B:42:0x017d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r19, android.view.View r20, android.view.ViewGroup r21) {
        /*
            Method dump skipped, instructions count: 1966
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.chatroom.ui.ub.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        int i16 = this.f61563r;
        int i17 = this.f61564s;
        if (i16 < 0 || i16 > i17) {
            this.f61563r = i17 - 16;
        }
        SelectedMemberChattingRecordUI selectedMemberChattingRecordUI = this.f61566u;
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(selectedMemberChattingRecordUI.f61064m);
        String str = this.f61561p;
        if (!zK0 && nt0.w1.K(selectedMemberChattingRecordUI.f61064m)) {
            s(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().s5(str, i17 - this.f61563r));
        } else {
            if (nt0.w1.K(selectedMemberChattingRecordUI.f61064m)) {
                return;
            }
            s(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Q4(str, this.f61562q, i17 - this.f61563r));
        }
    }

    public boolean t(CharSequence charSequence, TextView textView) {
        if (charSequence == null || charSequence.length() == 0) {
            textView.setVisibility(8);
            return false;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = textView.getContext();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, charSequence));
        textView.setVisibility(0);
        return true;
    }
}
