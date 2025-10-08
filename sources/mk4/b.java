package mk4;

import android.content.Intent;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s83.c f305691d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(s83.c cVar) {
        super(0);
        this.f305691d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f305691d.getIntent();
        if (intent != null) {
            return (MultiTaskInfo) intent.getParcelableExtra("fts_multi_task_info");
        }
        return null;
    }
}
