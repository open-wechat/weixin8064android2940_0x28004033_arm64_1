package lu2;

import android.content.Context;
import android.text.SpannableStringBuilder;
import com.tencent.mm.plugin.game.autogen.chatroom.TplBlock;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public final class h1 {

    /* renamed from: a */
    public final List f300651a = new ArrayList();

    public final void a(Context context, List tplBlockList, boolean z16, f1 f1Var) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        List list;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tplBlockList, "tplBlockList");
        if (x8.L0(tplBlockList)) {
            return;
        }
        LinkedList<b1> linkedList = new LinkedList();
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = tplBlockList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            list = this.f300651a;
            if (!zHasNext) {
                break;
            }
            TplBlock tplBlock = (TplBlock) it.next();
            String str = tplBlock.username;
            if (str != null) {
                ((ArrayList) list).add(str);
            }
            int i16 = tplBlock.type;
            if (i16 == 0) {
                String str2 = tplBlock.content;
                if (str2 != null) {
                    stringBuffer.append(str2);
                }
            } else if (i16 != 1) {
                if (i16 == 2) {
                    String str3 = tplBlock.username;
                    if (str3 != null) {
                        du2.h hVarFa = ((bu2.d) ((du2.g) bv4.n0.c(du2.g.class))).fa(str3);
                        if (hVarFa != null) {
                            stringBuffer.append(((hu2.e) hVarFa).field_nickName);
                        } else {
                            stringBuffer.append(tplBlock.content);
                        }
                    } else {
                        stringBuffer.append(tplBlock.content);
                    }
                }
            } else if (tplBlock.content != null) {
                b1 b1Var = new b1(0, 0, null, null, false, 31, null);
                b1Var.f300613a = stringBuffer.length();
                b1Var.f300614b = stringBuffer.length() + tplBlock.content.length();
                b1Var.f300615c = tplBlock.jump_info;
                b1Var.f300616d = tplBlock.username;
                b1Var.f300617e = tplBlock.can_be_at;
                linkedList.add(b1Var);
                stringBuffer.append(tplBlock.content);
            }
        }
        if (stringBuffer.length() == 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(stringBuffer);
        for (b1 b1Var2 : linkedList) {
            spannableStringBuilder.setSpan(new g1(b1Var2, z16, context, f1Var), b1Var2.f300613a, b1Var2.f300614b, 33);
        }
        if (f1Var != null) {
            f1Var.a(spannableStringBuilder);
        }
        ((bu2.d) ((du2.g) bv4.n0.c(du2.g.class))).da(list, null);
    }
}
