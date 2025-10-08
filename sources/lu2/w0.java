package lu2;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.Color;
import com.tencent.mm.plugin.game.autogen.chatroom.TagInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.UserRole;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ du2.h f300704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f300705e;

    public w0(x0 x0Var, du2.h hVar) {
        this.f300705e = x0Var;
        this.f300704d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        GradientDrawable gradientDrawable;
        x0 x0Var = this.f300705e;
        ImageView imageView = x0Var.f300735a.f300716p;
        du2.h hVar = this.f300704d;
        imageView.setContentDescription(((hu2.e) hVar).field_nickName);
        TextView textView = x0Var.f300735a.f300719s;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = x0Var.f300735a.f300710g;
        String str = ((hu2.e) hVar).field_nickName;
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
        TagInfo tagInfo = ((hu2.e) hVar).field_tagInfo;
        if (tagInfo == null || x8.K0(tagInfo.desc)) {
            x0Var.f300735a.f300720t.setVisibility(8);
        } else {
            x0Var.f300735a.f300720t.setVisibility(0);
            String string = x0Var.f300735a.f300710g.getString(R.string.fpo, tagInfo.desc);
            TextView textView2 = x0Var.f300735a.f300720t;
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = x0Var.f300735a.f300710g;
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, string));
            Color color = tagInfo.color;
            if (color != null) {
                String str2 = color.dark_color;
                if (str2 == null) {
                    str2 = "";
                }
                Integer numL = bu2.y.l(str2);
                if (numL != null) {
                    x0Var.f300735a.f300720t.setTextColor(numL.intValue());
                }
            }
        }
        UserRole userRole = ((hu2.e) hVar).field_userRole;
        boolean z17 = true;
        if (userRole == null || userRole.role_icon == null) {
            x0Var.f300735a.f300722v.setVisibility(8);
            z16 = false;
        } else {
            x0Var.f300735a.f300722v.setVisibility(0);
            aw2.y.a().e(x0Var.f300735a.f300722v, userRole.role_icon.icon_url, null, null);
            z16 = true;
        }
        if (userRole == null || x8.K0(userRole.desc)) {
            x0Var.f300735a.f300723w.setVisibility(8);
            z17 = z16;
        } else {
            x0Var.f300735a.f300723w.setVisibility(0);
            x0Var.f300735a.f300723w.setText(userRole.desc);
            String str3 = userRole.word_color;
            if (str3 == null) {
                str3 = "";
            }
            Integer numL2 = bu2.y.l(str3);
            if (numL2 != null) {
                x0Var.f300735a.f300723w.setTextColor(numL2.intValue());
            }
        }
        if (z17) {
            String str4 = userRole.background_color;
            boolean z18 = x8.f182599a;
            Integer numL3 = bu2.y.l(str4 != null ? str4 : "");
            if (numL3 != null && (gradientDrawable = (GradientDrawable) x0Var.f300735a.f300721u.getBackground()) != null) {
                gradientDrawable.setColor(numL3.intValue());
            }
        }
        View view = x0Var.f300735a.f300721u;
        int i16 = z17 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$6$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$6$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        x0Var.f300735a.f300721u.setOnClickListener(new v0(this, userRole));
    }
}
