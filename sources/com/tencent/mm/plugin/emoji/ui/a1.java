package com.tencent.mm.plugin.emoji.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiEditorActivity f92492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f92493e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f92494f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(EmojiEditorActivity emojiEditorActivity, String str, List list, Continuation continuation) {
        super(2, continuation);
        this.f92492d = emojiEditorActivity;
        this.f92493e = str;
        this.f92494f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f92492d, this.f92493e, this.f92494f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws ClassNotFoundException {
        a1 a1Var = (a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws ClassNotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        EmojiEditorActivity emojiEditorActivity = this.f92492d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = emojiEditorActivity.B;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorActivity", "start EmojiAddCustomDialogUI", null);
        Intent intent = new Intent(emojiEditorActivity, (Class<?>) EmojiAddCustomDialogUI.class);
        String str = this.f92493e;
        intent.putExtra("extra_id", str);
        List list = this.f92494f;
        intent.putStringArrayListExtra("extra_wordings", new ArrayList<>(list));
        intent.putExtra("extra_upload_scene", !list.isEmpty() ? 1 : 0);
        intent.putExtra("extra_scence", emojiEditorActivity.U6());
        intent.putExtra("extra_move_to_top", true);
        intent.putExtra("EXTRA_SESSION_ID", emojiEditorActivity.f92391x);
        intent.putExtra("extra_username", nt0.w1.s());
        intent.putExtra("key_is_selfie", false);
        intent.addFlags(65536);
        intent.putExtra("extra_id", str);
        if (emojiEditorActivity.getIntent().hasExtra("finder_object_bytes")) {
            intent.putExtra("finder_object_bytes", emojiEditorActivity.getIntent().getByteArrayExtra("finder_object_bytes"));
        }
        intent.putExtra("is_upload_wxam", emojiEditorActivity.f92375e);
        emojiEditorActivity.K6(intent);
        emojiEditorActivity.startActivityForResult(intent, 1);
        emojiEditorActivity.f92392y = 4L;
        return oh5.f0.f319900a;
    }
}
