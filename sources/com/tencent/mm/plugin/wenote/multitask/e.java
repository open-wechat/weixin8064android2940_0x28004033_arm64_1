package com.tencent.mm.plugin.wenote.multitask;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;
import b93.v;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.eg4;
import wq4.el4;

/* loaded from: classes9.dex */
public final class e extends v {
    public String A;

    /* renamed from: x */
    public final NoteEditorUI f177935x;

    /* renamed from: y */
    public int f177936y;

    /* renamed from: z */
    public String f177937z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(NoteEditorUI activity, s83.c pageAdapter) {
        super(pageAdapter);
        o.g(activity, "activity");
        o.g(pageAdapter, "pageAdapter");
        this.f177935x = activity;
        this.f177937z = "";
        this.A = "";
        m2.j("MicroMsg.NoteMultiTaskHelper", "create, NoteEditorUI:%s", Integer.valueOf(activity.hashCode()));
    }

    @Override // b93.v
    public void O(b93.g gVar) {
        NoteEditorUI noteEditorUI;
        if (a() && (noteEditorUI = this.f177935x) != null) {
            noteEditorUI.hideVKB();
        }
        super.O(gVar);
    }

    @Override // b93.b, b93.e
    public void j() {
        if (this.f177936y == 0) {
            return;
        }
        try {
            el4 el4Var = new el4();
            el4Var.set(0, Integer.valueOf(this.f177936y));
            el4Var.set(1, this.f177937z);
            MultiTaskInfo multiTaskInfo = this.f13397a;
            eg4 eg4VarE0 = multiTaskInfo != null ? multiTaskInfo.E0() : null;
            if (eg4VarE0 != null) {
                eg4VarE0.set(1, this.A);
            }
            MultiTaskInfo multiTaskInfo2 = this.f13397a;
            if (multiTaskInfo2 == null) {
                return;
            }
            multiTaskInfo2.field_data = el4Var.toByteArray();
        } catch (Exception e16) {
            m2.e("MicroMsg.NoteMultiTaskHelper", "onMenuMultiTaskSelected error, ex = " + e16.getMessage(), null);
        }
    }

    @Override // b93.b
    public void r(Bitmap bitmap, boolean z16) {
        if (z16) {
            m2.j("MicroMsg.NoteMultiTaskHelper", "ended, remove historyTaskInfo", null);
            D();
        } else {
            m2.j("MicroMsg.NoteMultiTaskHelper", "not ended update historyTaskInfo", null);
            m(bitmap);
        }
    }

    @Override // b93.b
    public boolean w() {
        return true;
    }

    @Override // b93.b
    public boolean x() {
        return true;
    }

    @Override // b93.v, b93.b
    public void y(int i16, String str) {
        Activity activity;
        Activity activity2;
        Window window;
        View decorView;
        super.y(i16, str);
        boolean zA = a();
        s83.c cVar = this.f13431d;
        if (zA) {
            if (cVar != null && (activity2 = cVar.getActivity()) != null && (window = activity2.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                decorView.setBackgroundColor(0);
            }
            if (cVar != null && (activity = cVar.getActivity()) != null) {
                activity.overridePendingTransition(R.anim.bc, 0);
            }
            tw4.f.c(cVar != null ? cVar.getActivity() : null, null);
        }
        if (cVar != null) {
            cVar.l();
        }
    }
}
