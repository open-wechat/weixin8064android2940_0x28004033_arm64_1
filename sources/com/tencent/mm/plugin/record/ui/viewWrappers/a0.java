package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.plugin.record.ui.RecordVoiceBaseView;
import com.tencent.mm.plugin.record.ui.f0;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.u7;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dl.ba;
import dw0.x0;
import ht.o0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import jt.c1;
import oh3.a3;
import oh3.z0;
import oh3.z2;
import wq4.zk0;

/* loaded from: classes7.dex */
public class a0 implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final a3 f146284a = new a3();

    /* renamed from: b, reason: collision with root package name */
    public RecordVoiceBaseView f146285b;

    @Override // com.tencent.mm.plugin.record.ui.f0
    public View a(Context context) {
        View viewInflate = View.inflate(context, R.layout.f45396cd3, null);
        ((RecordVoiceBaseView) viewInflate.findViewById(R.id.p5y)).setVoiceHelper(this.f146284a);
        return viewInflate;
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public void b(View view, int i16, rh3.b bVar, Object obj) {
        TextView textView = (TextView) view.findViewById(R.id.lp8);
        this.f146285b = (RecordVoiceBaseView) view.findViewById(R.id.p5y);
        zk0 zk0Var = bVar.f345980a;
        if (zk0Var != null) {
            int i17 = zk0Var.f416120y;
            String string = textView.getContext().getString(R.string.f46572zm);
            ((o0) ((c1) n0.c(c1.class))).getClass();
            textView.setText(String.format("%s %s\"", string, Integer.valueOf((int) x0.m(i17))));
        } else {
            textView.setText(textView.getContext().getString(R.string.f46572zm));
        }
        int i18 = bVar.f345984e;
        if (i18 == 0) {
            this.f146285b.setVisibility(8);
            textView.setVisibility(0);
            return;
        }
        if (i18 == 1) {
            textView.setVisibility(8);
            this.f146285b.setVisibility(0);
            String strB = z0.b(bVar);
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212390a = 17;
            baVar.f212395f = bVar.f345980a;
            favoriteOperationEvent.e();
            int i19 = favoriteOperationEvent.f51592h.f212472a;
            if (!w6.k(strB)) {
                if (x8.K0(bVar.f345980a.f416107s)) {
                    textView.setVisibility(0);
                    this.f146285b.setVisibility(8);
                } else {
                    long j16 = bVar.f345981b.field_localId;
                    String str = bVar.f345980a.f416107s;
                    FavoriteOperationEvent favoriteOperationEvent2 = new FavoriteOperationEvent();
                    ba baVar2 = favoriteOperationEvent2.f51591g;
                    baVar2.f212390a = 16;
                    baVar2.f212394e = bVar.f345981b.field_localId;
                    favoriteOperationEvent2.e();
                }
            }
            RecordVoiceBaseView recordVoiceBaseView = this.f146285b;
            int i26 = bVar.f345980a.f416120y;
            recordVoiceBaseView.getClass();
            boolean z16 = x8.f182599a;
            if (strB == null) {
                strB = "";
            }
            recordVoiceBaseView.f146116m = strB;
            recordVoiceBaseView.f146117n = i19;
            if (recordVoiceBaseView.f146115i != i26) {
                recordVoiceBaseView.f146115i = i26;
                StringBuilder sb6 = new StringBuilder();
                ((o0) ((c1) n0.c(c1.class))).getClass();
                sb6.append((int) x0.m(i26));
                sb6.append("''");
                recordVoiceBaseView.setText(sb6.toString());
            }
        }
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public void destroy() {
        a3 a3Var = this.f146284a;
        a3Var.c();
        SensorController sensorController = a3.f319617p;
        if (sensorController != null) {
            sensorController.a();
        }
        u7 u7Var = a3Var.f319623i;
        if (u7Var != null) {
            u7Var.b();
        }
        a3.f319617p = null;
        ((LinkedList) a3Var.f319626o).clear();
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public void pause() {
        a3 a3Var = this.f146284a;
        if (a3Var != null) {
            List list = a3Var.f319626o;
            if (((LinkedList) list).size() > 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    RecordVoiceBaseView recordVoiceBaseView = (RecordVoiceBaseView) ((z2) it.next());
                    recordVoiceBaseView.c();
                    recordVoiceBaseView.f146114h.c();
                }
            }
        }
    }
}
