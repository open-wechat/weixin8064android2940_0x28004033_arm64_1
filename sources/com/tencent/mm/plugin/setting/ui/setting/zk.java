package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class zk extends com.tencent.mm.ui.r9 {

    /* renamed from: o */
    public final Context f152274o;

    /* renamed from: p */
    public final int f152275p;

    /* renamed from: q */
    public final /* synthetic */ SettingsSelectBgUI f152276q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk(SettingsSelectBgUI settingsSelectBgUI, Context context, int i16) {
        super(context, new mv0.i0());
        this.f152276q = settingsSelectBgUI;
        this.f152274o = context;
        this.f152275p = i16;
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        mv0.i0 i0Var = (mv0.i0) obj;
        if (i0Var == null) {
            i0Var = new mv0.i0();
        }
        i0Var.a(cursor);
        return i0Var;
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    public int getCount() {
        return j().getCount() + 2;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        ip ipVar;
        View viewInflate;
        Bitmap bitmapD0;
        Context context = this.f152274o;
        if (view == null) {
            viewInflate = View.inflate(context, R.layout.cm0, null);
            int i17 = this.f152275p;
            viewInflate.setLayoutParams(new AbsListView.LayoutParams(i17, i17));
            ipVar = new ip();
            ipVar.f151680a = (LinearLayout) viewInflate.findViewById(R.id.mi6);
            ipVar.f151681b = (LinearLayout) viewInflate.findViewById(R.id.mi5);
            ipVar.f151682c = (LinearLayout) viewInflate.findViewById(R.id.mi_);
            ipVar.f151683d = (LinearLayout) viewInflate.findViewById(R.id.mia);
            ipVar.f151684e = (LinearLayout) viewInflate.findViewById(R.id.mi4);
            viewInflate.setTag(ipVar);
        } else {
            ipVar = (ip) view.getTag();
            viewInflate = view;
        }
        int iJ1 = com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().d().l(12311, null), -2);
        ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
        mv0.b bVarAa = mv0.r0.aa();
        SettingsSelectBgUI settingsSelectBgUI = this.f152276q;
        mv0.a aVarE0 = bVarAa.e0(settingsSelectBgUI.f151252n);
        if (i16 == 0) {
            boolean z16 = settingsSelectBgUI.f151251m;
            if (!(z16 && iJ1 == -2) && (!(!z16 && iJ1 == -2 && aVarE0 == null) && (aVarE0 == null || aVarE0.f307163b != -2))) {
                ipVar.a("downloaded");
            } else {
                ipVar.a("using");
            }
            ((ImageView) viewInflate.findViewById(R.id.mi8)).setBackgroundResource(R.drawable.cyk);
            return viewInflate;
        }
        if (i16 == 1) {
            boolean z17 = settingsSelectBgUI.f151251m;
            if (!(z17 && iJ1 == 0) && (!(!z17 && iJ1 == 0 && aVarE0 == null) && (aVarE0 == null || aVarE0.f307163b != 0))) {
                ipVar.a("downloaded");
            } else {
                ipVar.a("using");
            }
            Resources resources = context.getResources();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(R.drawable.bh8));
            arrayList.add(resources);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSelectBgUI$BgAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/setting/ui/setting/SettingsSelectBgUI$BgAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            ((ImageView) viewInflate.findViewById(R.id.mi8)).setImageBitmap(com.tencent.mm.sdk.platformtools.x.o0(bitmapDecodeResource, true, settingsSelectBgUI.f151246e));
            return viewInflate;
        }
        mv0.i0 i0Var = (mv0.i0) getItem(i16 - 2);
        ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
        mv0.j0 j0VarFa = mv0.r0.fa();
        if (rg0.j1.u().l()) {
            StringBuilder sb6 = new StringBuilder();
            j0VarFa.getClass();
            sb6.append(gs1.a.a());
            sb6.append(i0Var.f307243a + "_" + i0Var.f307249g + "_thumb.jpg");
            bitmapD0 = com.tencent.mm.sdk.platformtools.x.d0(sb6.toString());
        } else {
            Resources resources2 = settingsSelectBgUI.getResources();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(R.drawable.bks));
            arrayList2.add(resources2);
            Object obj2 = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSelectBgUI$BgAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            bitmapD0 = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
            ie0.a.e(obj2, bitmapD0, "com/tencent/mm/plugin/setting/ui/setting/SettingsSelectBgUI$BgAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        }
        if (bitmapD0 == null) {
            int i18 = i0Var.f307243a;
            int i19 = i0Var.f307249g;
            j0VarFa.getClass();
            if (j0VarFa.f307259d.delete("packageinfo2", "id= ? and type =?", new String[]{"" + i18, "" + i19}) > 0) {
                j0VarFa.doNotify();
            }
            return viewInflate;
        }
        ((ImageView) viewInflate.findViewById(R.id.mi8)).setImageBitmap(com.tencent.mm.sdk.platformtools.x.o0(bitmapD0, true, 10.0f));
        int i26 = i0Var.f307248f;
        if (i26 != 1) {
            if (i26 != 2) {
                if (i26 == 3) {
                    ipVar.a("downloading");
                } else if (i26 == 4) {
                    ipVar.a("canceling");
                } else if (i26 == 5) {
                    ipVar.a("undownloaded");
                }
            } else if (settingsSelectBgUI.f151251m || aVarE0 == null || aVarE0.f307163b != i0Var.f307243a) {
                ipVar.a("downloaded");
            } else {
                ipVar.a("using");
            }
        } else if (settingsSelectBgUI.f151251m || aVarE0 == null || aVarE0.f307163b == i0Var.f307243a) {
            ipVar.a("using");
        } else {
            ipVar.a("downloaded");
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
        mv0.j0 j0VarFa = mv0.r0.fa();
        j0VarFa.getClass();
        s(j0VarFa.f307259d.a("select packageinfo2.localId,packageinfo2.id,packageinfo2.version,packageinfo2.name,packageinfo2.size,packageinfo2.packname,packageinfo2.status,packageinfo2.type,packageinfo2.reserved1,packageinfo2.reserved2,packageinfo2.reserved3,packageinfo2.reserved4 from packageinfo2   where packageinfo2.type=1", null, 0));
        notifyDataSetChanged();
    }
}
