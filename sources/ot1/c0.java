package ot1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import tw4.a9;
import wq4.gg0;

/* loaded from: classes10.dex */
public class c0 extends a9 implements View.OnClickListener {

    /* renamed from: e */
    public final LinkedList f322251e;

    /* renamed from: f */
    public final Context f322252f;

    /* renamed from: g */
    public int f322253g = 0;

    /* renamed from: h */
    public boolean f322254h = false;

    /* renamed from: i */
    public final ArrayList f322255i = new ArrayList();

    /* renamed from: m */
    public final a0 f322256m;

    public c0(Context context, LinkedList linkedList) {
        a0 a0Var = new a0(null);
        this.f322256m = a0Var;
        if (linkedList == null) {
            throw new IllegalAccessError("must has emoji banner list");
        }
        this.f322252f = context;
        LinkedList linkedList2 = new LinkedList();
        this.f322251e = linkedList2;
        linkedList2.addAll(linkedList);
        a0Var.f322221a = this;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        LinkedList linkedList = this.f322251e;
        if (linkedList == null) {
            return 0;
        }
        if (linkedList.size() == 1) {
            return 1;
        }
        return linkedList.size() * 60;
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object obj) {
        int i16 = this.f322253g;
        if (i16 <= 0) {
            return super.getItemPosition(obj);
        }
        this.f322253g = i16 - 1;
        return -2;
    }

    @Override // tw4.a9, androidx.viewpager.widget.a
    public void notifyDataSetChanged() {
        if (this.f322254h) {
            m2.j("MicroMsg.emoji.EmojiStoreVpHeaderAdapter", "has destroy need to notify", null);
        } else {
            this.f322253g = getCount();
            super.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/adapter/EmojiStoreVpHeaderAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.emoji.model.b bVar = (com.tencent.mm.plugin.emoji.model.b) this.f322251e.get(((Integer) view.getTag(R.id.dbf)).intValue());
        if (bVar != null) {
            if (bVar.f92148c) {
                cu1.m.a(this.f322252f, bVar.f92146a, true);
            } else {
                gg0 gg0Var = bVar.f92147b.f406527d;
                if (gg0Var != null) {
                    g0.INSTANCE.c(11929, 0);
                    cu1.m.e(this.f322252f, gg0Var, false, 15, -1, -1, "", 8, true);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreVpHeaderAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
