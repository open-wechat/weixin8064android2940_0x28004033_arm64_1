package com.tencent.mm.plugin.textstatus.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class l3 {
    public l3(kotlin.jvm.internal.i iVar) {
    }

    public static void b(l3 l3Var, Context context, String str, int i16, String str2, Integer num, View view, String str3, String str4, int i17, Object obj) {
        int i18;
        int i19;
        Activity activity;
        String str5 = (i17 & 2) != 0 ? "" : str;
        String scene = (i17 & 8) != 0 ? "SCENE_DEFAULT" : str2;
        Integer num2 = (i17 & 16) != 0 ? null : num;
        View view2 = (i17 & 32) != 0 ? null : view;
        String exitAnimStyle = (i17 & 64) != 0 ? "VALUE_EXIT_CARD_ANIM_AVATAR_STYLE" : str3;
        String str6 = (i17 & 128) == 0 ? str4 : "";
        l3Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(exitAnimStyle, "exitAnimStyle");
        l3Var.a(context, str5);
        Intent intent = new Intent(context, (Class<?>) TextStatusCardFeedsActivity.class);
        intent.putExtra("KEY_USER_NAME", str5);
        intent.putExtra("KEY_FROM_SCENE", scene);
        boolean z16 = true;
        if (!s44.r1.j() || view2 == null) {
            i18 = -1;
            i19 = -1;
        } else {
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            i19 = iArr[0];
            i18 = iArr[1];
        }
        intent.putExtra("KEY_START_CARD_ANIM_X_OFFSET", i19);
        intent.putExtra("KEY_START_CARD_ANIM_Y_OFFSET", i18);
        intent.putExtra("KEY_EXIT_CARD_ANIM_STYLE", exitAnimStyle);
        if (num2 != null) {
            num2.intValue();
            intent.putExtra("KEY_SCROLL_INDEX", num2.intValue());
        }
        if (str6 != null && str6.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            intent.putExtra("KEY_SCROLL_STATUS_ID", str6);
        }
        boolean z17 = context instanceof Activity;
        Activity activity2 = z17 ? (Activity) context : null;
        if (activity2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity2, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusCardFeedsActivity$Companion", "startForResult", "(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Landroid/view/View;Ljava/lang/String;Ljava/lang/String;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCardFeedsActivity", "startForResult context=" + context + ", userName=" + str5 + ", requestCode=" + i16 + ", scene=" + scene + ", scrollIndex=" + num2 + ", scrollStatusId=" + str6 + ", archorView=" + view2, null);
        if (i19 == -1 || i18 == -1) {
            activity = z17 ? (Activity) context : null;
            if (activity != null) {
                activity.overridePendingTransition(R.anim.df, R.anim.p);
                return;
            }
            return;
        }
        activity = z17 ? (Activity) context : null;
        if (activity != null) {
            activity.overridePendingTransition(0, 0);
        }
    }

    public final void a(Context context, String str) {
        int iIntValue;
        TextStatusCardFeedsActivity.f163540q.clear();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(cb.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        cb cbVar = (cb) c1VarA;
        cbVar.f163854g = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = cbVar.f163852e;
        for (Object obj : arrayList) {
            if (obj instanceof b64.f) {
                b64.f fVar = (b64.f) obj;
                if (!linkedHashMap.containsKey(fVar.field_UserName)) {
                    String field_UserName = fVar.field_UserName;
                    kotlin.jvm.internal.o.f(field_UserName, "field_UserName");
                    l3 l3Var = TextStatusCardFeedsActivity.f163539p;
                    LinkedList linkedList = TextStatusCardFeedsActivity.f163540q;
                    linkedHashMap.put(field_UserName, Integer.valueOf(linkedList.size()));
                    linkedList.add(new LinkedList());
                }
                Integer num = (Integer) linkedHashMap.get(fVar.field_UserName);
                iIntValue = num != null ? num.intValue() : 0;
                l3 l3Var2 = TextStatusCardFeedsActivity.f163539p;
                LinkedList linkedList2 = (LinkedList) ph5.n0.Y(TextStatusCardFeedsActivity.f163540q, iIntValue);
                if (linkedList2 != null) {
                    linkedList2.add(obj);
                }
            } else if (obj instanceof c64.c) {
                Iterator it = ((c64.c) obj).f19818d.f341982b.iterator();
                while (it.hasNext()) {
                    List listN = r44.f0.f341985a.H().n(((b64.f) it.next()).field_UserName);
                    l3 l3Var3 = TextStatusCardFeedsActivity.f163539p;
                    TextStatusCardFeedsActivity.f163540q.add(new LinkedList(listN));
                }
            } else if (obj instanceof e64.n1) {
                b64.f fVarA = u54.b.a((e64.n1) obj);
                p64.y1 y1Var = p64.y1.f325515a;
                String strB = p64.y1.b(y1Var, y1Var.a(fVarA.field_CreateTime * 1000), null, 2, null);
                if (!linkedHashMap.containsKey(strB)) {
                    l3 l3Var4 = TextStatusCardFeedsActivity.f163539p;
                    LinkedList linkedList3 = TextStatusCardFeedsActivity.f163540q;
                    linkedHashMap.put(strB, Integer.valueOf(linkedList3.size()));
                    linkedList3.add(new LinkedList());
                }
                Integer num2 = (Integer) linkedHashMap.get(strB);
                iIntValue = num2 != null ? num2.intValue() : 0;
                l3 l3Var5 = TextStatusCardFeedsActivity.f163539p;
                LinkedList linkedList4 = (LinkedList) ph5.n0.Y(TextStatusCardFeedsActivity.f163540q, iIntValue);
                if (linkedList4 != null) {
                    linkedList4.add(fVarA);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCardFeedsActivity", "prepareStart, " + str + ", dataSize=" + arrayList.size() + ", itemsSnapShot Size=" + TextStatusCardFeedsActivity.f163540q.size(), null);
    }
}
