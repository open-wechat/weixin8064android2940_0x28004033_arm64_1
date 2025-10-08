package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class ff extends BaseAdapter {

    /* renamed from: d */
    public final com.tencent.mm.storage.e2 f158567d;

    /* renamed from: e */
    public final Context f158568e;

    /* renamed from: f */
    public gf f158569f;

    /* renamed from: g */
    public final /* synthetic */ SnsChatRoomMemberUI f158570g;

    public ff(SnsChatRoomMemberUI snsChatRoomMemberUI, Context context, com.tencent.mm.storage.e2 e2Var, String str, List list, String str2) {
        this.f158570g = snsChatRoomMemberUI;
        this.f158567d = e2Var;
        this.f158568e = context;
    }

    public df a(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter");
        int i17 = SnsChatRoomMemberUI.f157094t;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        List list = this.f158570g.f157103p;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        df dfVar = (df) ((ArrayList) list).get(i16);
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter");
        return dfVar;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter");
        int i16 = SnsChatRoomMemberUI.f157094t;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        List list = this.f158570g.f157103p;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        int size = ((ArrayList) list).size();
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter");
        return size;
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter");
        df dfVarA = a(i16);
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter");
        return dfVarA;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter");
        long j16 = i16;
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter");
        return j16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        hf hfVar;
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter");
        Context context = this.f158568e;
        if (view == null) {
            view = View.inflate(context, R.layout.cqw, null);
            hfVar = new hf(null);
            hfVar.f158692a = (ImageView) view.findViewById(R.id.mh7);
            hfVar.f158693b = (TextView) view.findViewById(R.id.mh9);
            hfVar.f158693b.setMaxWidth((((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth() * 2) / 3);
            hfVar.f158694c = (TextView) view.findViewById(R.id.mh_);
            view.setTag(hfVar);
        } else {
            hfVar = (hf) view.getTag();
        }
        if (this.f158569f != null) {
            view.setOnClickListener(new ef(this, i16));
        }
        TextView textView = hfVar.f158694c;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int i17 = SnsChatRoomMemberUI.f157094t;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        SnsChatRoomMemberUI snsChatRoomMemberUI = this.f158570g;
        List list = snsChatRoomMemberUI.f157103p;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI");
        df dfVar = (df) ((ArrayList) list).get(i16);
        if (dfVar != null) {
            rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
            ImageView imageView = hfVar.f158692a;
            com.tencent.mm.storage.d3 d3Var = dfVar.f158373a;
            ((com.tencent.mm.feature.avatar.w) zVar).aa(imageView, d3Var.h1());
            String strK6 = SnsChatRoomMemberUI.K6(snsChatRoomMemberUI, this.f158567d, d3Var.h1());
            String strF0 = !com.tencent.mm.sdk.platformtools.x8.K0(d3Var.F0()) ? d3Var.F0() : strK6;
            if (com.tencent.mm.sdk.platformtools.x8.K0(strF0)) {
                strF0 = d3Var.k2();
            }
            if (!strK6.equals("") && !strF0.equals(strK6)) {
                strF0 = strK6 + "( " + strF0 + " )";
            }
            hfVar.f158693b.setVisibility(0);
            TextView textView2 = hfVar.f158693b;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = hfVar.f158693b.getTextSize();
            ((w90.e) xVar).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strF0, textSize));
            if (hfVar.f158694c != null) {
                String strA = vx0.g.a(d3Var);
                if (TextUtils.isEmpty(strA)) {
                    hfVar.f158694c.setVisibility(8);
                } else {
                    hfVar.f158694c.setVisibility(0);
                    hfVar.f158694c.setText(strA);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI$ChatroomMemberAdapter");
        return view;
    }
}
