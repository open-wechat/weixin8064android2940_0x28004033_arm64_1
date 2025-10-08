package of5;

import com.tencent.shadow.core.common.Logger;

/* loaded from: classes11.dex */
public class a implements Logger {

    /* renamed from: a */
    public final String f319365a;

    public a(b bVar, String str) {
        this.f319365a = str;
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void debug(String str) {
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void error(String str) {
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void flush() {
    }

    @Override // com.tencent.shadow.core.common.Logger
    public String getName() {
        return this.f319365a;
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void info(String str) {
    }

    @Override // com.tencent.shadow.core.common.Logger
    public boolean isDebugEnabled() {
        return true;
    }

    @Override // com.tencent.shadow.core.common.Logger
    public boolean isErrorEnabled() {
        return true;
    }

    @Override // com.tencent.shadow.core.common.Logger
    public boolean isInfoEnabled() {
        return true;
    }

    @Override // com.tencent.shadow.core.common.Logger
    public boolean isTraceEnabled() {
        return true;
    }

    @Override // com.tencent.shadow.core.common.Logger
    public boolean isWarnEnabled() {
        return true;
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void trace(String str) {
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void warn(String str) {
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void debug(String str, Throwable th6) {
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void error(String str, Throwable th6) {
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void info(String str, Throwable th6) {
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void trace(String str, Throwable th6) {
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void warn(String str, Throwable th6) {
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void debug(String str, Object obj) {
        String.format(str, obj);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void error(String str, Object obj) {
        String.format(str, obj);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void info(String str, Object obj) {
        String.format(str, obj);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void trace(String str, Object obj) {
        String.format(str, obj);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void warn(String str, Object obj) {
        String.format(str, obj);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void debug(String str, Object obj, Object obj2) {
        String.format(str, obj, obj2);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void error(String str, Object obj, Object obj2) {
        String.format(str, obj, obj2);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void info(String str, Object obj, Object obj2) {
        String.format(str, obj, obj2);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void trace(String str, Object obj, Object obj2) {
        String.format(str, obj, obj2);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void warn(String str, Object obj, Object obj2) {
        String.format(str, obj, obj2);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void debug(String str, Object... objArr) {
        String.format(str, objArr);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void error(String str, Object... objArr) {
        String.format(str, objArr);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void info(String str, Object... objArr) {
        String.format(str, objArr);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void trace(String str, Object... objArr) {
        String.format(str, objArr);
    }

    @Override // com.tencent.shadow.core.common.Logger
    public void warn(String str, Object... objArr) {
        String.format(str, objArr);
    }
}
