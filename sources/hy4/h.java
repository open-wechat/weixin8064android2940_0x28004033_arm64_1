package hy4;

import com.tencent.mm.repairer.config.chatting.RepairerConfigChattingTextFilterRegex;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h f265723d = new h();

    public h() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Pattern.compile(qy1.d.g().f(new RepairerConfigChattingTextFilterRegex()));
    }
}
