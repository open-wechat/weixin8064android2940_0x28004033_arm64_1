package cl3;

import android.text.Editable;
import android.widget.EditText;
import com.tencent.mm.plugin.repairer.ui.CDNDebugIPConfigUI;
import java.lang.reflect.Field;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f24829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Field f24830e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Class f24831f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CDNDebugIPConfigUI f24832g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(EditText editText, Field field, Class cls, CDNDebugIPConfigUI cDNDebugIPConfigUI) {
        super(0);
        this.f24829d = editText;
        this.f24830e = field;
        this.f24831f = cls;
        this.f24832g = cDNDebugIPConfigUI;
    }

    @Override // di5.a
    public Object invoke() {
        Object objM311constructorimpl;
        Editable text = this.f24829d.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        String string = wk5.n0.q0(text).toString();
        Field field = this.f24830e;
        Class cls = this.f24831f;
        CDNDebugIPConfigUI cDNDebugIPConfigUI = this.f24832g;
        try {
            Result.Companion companion = Result.INSTANCE;
            field.set(cls, string);
            cDNDebugIPConfigUI.e.edit().putString(field.getName(), string).apply();
            objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Result.m314exceptionOrNullimpl(objM311constructorimpl);
        return Result.m310boximpl(objM311constructorimpl);
    }
}
