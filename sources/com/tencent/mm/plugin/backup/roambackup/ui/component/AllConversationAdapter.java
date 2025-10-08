package com.tencent.mm.plugin.backup.roambackup.ui.component;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.storage.p3;
import gl.d4;
import hh1.g;
import hh1.i;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph1.e;
import ph1.l;
import ph1.m;
import ph1.u;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0014J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0014R\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0012R0\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u0013j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r`\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/component/AllConversationAdapter;", "Lph1/u;", "Landroid/content/Intent;", "intent", "", "Lph1/m;", "convList", "Loh5/f0;", "initAdapter", "Landroid/content/Context;", "ctx", "", d4.COL_USERNAME, "", "getSpannedName", "Lph1/l;", "createSortTypeAdapter", "TAG", "Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "spannedName", "Ljava/util/HashMap;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class AllConversationAdapter extends u {
    public static final int $stable = 8;
    private final String TAG = "AllConversationAdapter";
    private final HashMap<String, CharSequence> spannedName = new HashMap<>();

    @Override // ph1.u
    public l createSortTypeAdapter(Context ctx) {
        o.g(ctx, "ctx");
        return new e(ctx, this);
    }

    @Override // ph1.u
    public CharSequence getSpannedName(Context ctx, String username) {
        o.g(ctx, "ctx");
        o.g(username, "username");
        CharSequence charSequence = this.spannedName.get(username);
        if (charSequence != null) {
            return charSequence;
        }
        CharSequence charSequenceC = i.f261624a.c(ctx, username);
        this.spannedName.put(username, charSequenceC);
        return charSequenceC;
    }

    @Override // ph1.u
    public void initAdapter(Intent intent, List<m> convList) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        o.g(intent, "intent");
        o.g(convList, "convList");
        setShowSize(intent.getBooleanExtra("contactListShowSize", false));
        setShowMore(intent.getBooleanExtra("contactAdapterShowDot3Icon", false));
        convList.clear();
        for (p3 p3Var : i.f261624a.a()) {
            String strL1 = p3Var.l1();
            o.f(strL1, "getUsername(...)");
            convList.add(new m(strL1, p3Var.F0(), 0L, false, 8, null));
        }
        if (getShowSize()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            g gVar = new g();
            gVar.c(0L, jCurrentTimeMillis);
            for (m mVar : convList) {
                mVar.f327238c = ((Number) gVar.b(mVar.f327236a, 0L, jCurrentTimeMillis).f319915d).longValue();
            }
        }
    }
}
