package com.tencent.mm.plugin.textstatus.ui;

import android.content.Intent;
import android.text.Editable;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.regex.Matcher;

/* loaded from: classes10.dex */
public final class p7 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164241d;

    public p7(TextStatusEditActivity textStatusEditActivity) {
        this.f164241d = textStatusEditActivity;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String string;
        CharSequence text;
        int itemId = menuItem.getItemId();
        TextStatusEditActivity textStatusEditActivity = this.f164241d;
        if (itemId == R.id.jgs) {
            z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
            AppCompatActivity context = textStatusEditActivity.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            e64.h2 h2Var = (e64.h2) ((y80.e) eVar).ya(context, 8, e64.h2.class);
            if (h2Var != null) {
                h2Var.U++;
            }
            h7 h7Var = TextStatusEditActivity.f163629p2;
            textStatusEditActivity.i7();
            return;
        }
        if (itemId == R.id.jgx) {
            z80.e eVar2 = (z80.e) bv4.n0.c(z80.e.class);
            AppCompatActivity context2 = textStatusEditActivity.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            e64.h2 h2Var2 = (e64.h2) ((y80.e) eVar2).ya(context2, 8, e64.h2.class);
            if (h2Var2 != null) {
                h2Var2.V++;
            }
            h7 h7Var2 = TextStatusEditActivity.f163629p2;
            Intent intent = new Intent();
            ((e80.e1) bv4.n0.c(e80.e1.class)).getClass();
            intent.putExtra("key_edit_video_max_time_length", ((fi3.a) fi3.b.f229606b.a()).f229605i);
            intent.putExtra("key_edit_text_color", "#0E9CE6");
            intent.putExtra("album_is_from_text_status", true);
            intent.putExtra("edt_video_layout_from_text_status", "com.tencent.mm.plugin.textstatus.ui.TextStatusEditVideoPluginLayout");
            intent.putExtra("is_hide_album_footer", true);
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            AppCompatActivity context3 = textStatusEditActivity.getContext();
            kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type android.app.Activity");
            ((i70.e) oVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.c(context3, 6, 1, 22, 3, false, intent);
            return;
        }
        if (itemId != R.id.jgw) {
            if (itemId == R.id.jgv) {
                z80.e eVar3 = (z80.e) bv4.n0.c(z80.e.class);
                AppCompatActivity context4 = textStatusEditActivity.getContext();
                kotlin.jvm.internal.o.f(context4, "getContext(...)");
                e64.h2 h2Var3 = (e64.h2) ((y80.e) eVar3).ya(context4, 8, e64.h2.class);
                if (h2Var3 != null) {
                    h2Var3.f219153x1++;
                }
                h7 h7Var3 = TextStatusEditActivity.f163629p2;
                textStatusEditActivity.M6();
                return;
            }
            return;
        }
        h7 h7Var4 = TextStatusEditActivity.f163629p2;
        Editable text2 = textStatusEditActivity.Z6().getText();
        e64.y yVar = new e64.y();
        yVar.f219387d = textStatusEditActivity.V6().f219018g.f219264e;
        Matcher matcher = p64.z0.f325518b.matcher(text2.toString());
        while (matcher.find()) {
            yVar.f219390g.add(matcher.group(1));
        }
        TextView textView = textStatusEditActivity.f163642g;
        if (textView == null || (text = textView.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        yVar.f219388e = string;
        yVar.f219389f = text2.toString();
        Intent intent2 = new Intent();
        intent2.putExtra("BIZ_SCENE", 1);
        intent2.putExtra("EXT_BUFF", yVar.toByteArray());
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(2);
        arrayList.add(4);
        arrayList.add(1);
        arrayList.add(5);
        arrayList.add(3);
        intent2.putIntegerArrayListExtra("TAB_LIST", arrayList);
        textStatusEditActivity.overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Qb(textStatusEditActivity, intent2, 8);
    }
}
